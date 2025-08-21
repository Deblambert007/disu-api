package me.deblambert.disu.features.auth.service;

import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import me.deblambert.disu.common.utils.OTP.OtpUtils;
import me.deblambert.disu.common.utils.mail.MailUtils;
import me.deblambert.disu.features.auth.domain.dto.request.CreateUserRequest;
import me.deblambert.disu.features.auth.domain.dto.request.VerifyUserOtpRequest;
import me.deblambert.disu.features.permission.domain.entities.PermissionEntity;
import me.deblambert.disu.features.permission.repository.PermissionRepository;
import me.deblambert.disu.features.role.domain.entities.RoleEntity;
import me.deblambert.disu.features.role.repository.RoleRepository;
import me.deblambert.disu.features.user.domain.dto.response.UserResponse;
import me.deblambert.disu.features.user.domain.entities.UserEntity;
import me.deblambert.disu.features.user.domain.mapper.UserMapper;
import me.deblambert.disu.features.user.repository.UserRepository;
import org.apache.coyote.BadRequestException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final PermissionRepository permissionRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;
    private final MailUtils  mailUtils;
    private final OtpUtils otpUtils;
    private final RoleRepository roleRepository;

    @Transactional
    public UserResponse createUser(CreateUserRequest createUserRequest) throws BadRequestException {

        if (userRepository.existsByEmail(createUserRequest.email())) {
            throw new BadRequestException("Email already exists");
        }

        PermissionEntity permission = permissionRepository.findByName("DEFAULT_PERMISSION")
                .orElseGet(() -> {
                    PermissionEntity p = new PermissionEntity();
                    p.setName("DEFAULT_PERMISSION");
                    p.setDescription("Default permission");
                    return permissionRepository.save(p);
                });

        RoleEntity role = roleRepository.findByName("OWNER")
                .orElseGet(() -> {
                    RoleEntity r = new RoleEntity();
                    r.setName("OWNER");
                    r.setDescription("Account owner – full access");
                    r.setPermissions(Set.of(permission));
                    return roleRepository.save(r);
                });


        UserEntity user = new UserEntity();
        user.setUsername(createUserRequest.username());
        user.setEmail(createUserRequest.email());
        user.setPassword(this.passwordEncoder.encode(createUserRequest.password()));
        user.setOTP(this.otpUtils.generateOtp());
        user.setIsVerified(false);
        user.setRoles(Set.of(role));

        this.userRepository.save(user);
        this.mailUtils.sendOtpConfirmation(user.getEmail(), user.getUsername(), user.getOTP());

        return this.userMapper.toDto(user);
    }

    @Transactional
    public UserResponse verifyOtp(VerifyUserOtpRequest request) throws BadRequestException {
        var user = this.userRepository.findByEmail(request.email())
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        this.validateOtp(user, request.otp());

        user.setIsVerified(true);
        user.setOTP(null);
        this.userRepository.save(user);

        return this.userMapper.toDto(user);
    }

    private void validateOtp(UserEntity user, Integer otp) throws BadRequestException {
        if (user.getOTP() == null) {
            throw new BadRequestException("No OTP pending for this user");
        }

        if (!user.getOTP().equals(otp)) {
            throw new EntityNotFoundException("Invalid OTP");
        }
    }

}
