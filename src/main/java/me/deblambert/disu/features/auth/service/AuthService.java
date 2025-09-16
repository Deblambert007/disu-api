package me.deblambert.disu.features.auth.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import me.deblambert.disu.common.exceptions.error.entity.EntityAlreadyExistsException;
import me.deblambert.disu.common.utils.OTP.OtpUtils;
import me.deblambert.disu.common.utils.mail.MailUtils;
import me.deblambert.disu.config.security.auth.entity.CustomUserDetail;
import me.deblambert.disu.config.security.auth.utils.JwtUtils;
import me.deblambert.disu.features.auth.domain.dto.request.ConnectUserRequest;
import me.deblambert.disu.features.auth.domain.dto.request.CreateUserRequest;
import me.deblambert.disu.features.auth.domain.dto.request.VerifyUserOtpRequest;
import me.deblambert.disu.features.auth.domain.dto.response.ConnectUserResponse;
import me.deblambert.disu.features.auth.events.dto.AuthCreatedEvent;
import me.deblambert.disu.features.permission.domain.entities.PermissionEntity;
import me.deblambert.disu.features.permission.repository.PermissionRepository;
import me.deblambert.disu.features.role.domain.entities.RoleEntity;
import me.deblambert.disu.features.role.repository.RoleRepository;
import me.deblambert.disu.features.user.domain.dto.response.UserResponse;
import me.deblambert.disu.features.user.domain.entities.UserEntity;
import me.deblambert.disu.features.user.domain.mapper.UserMapper;
import me.deblambert.disu.features.user.repository.UserRepository;
import me.deblambert.disu.features.workspace.domain.entities.WorkspaceEntity;
import me.deblambert.disu.features.workspace.domain.entities.WorkspaceMemberEntity;
import me.deblambert.disu.features.workspace.repositories.WorkspaceMemberRepository;
import me.deblambert.disu.features.workspace.repositories.WorkspaceRepository;
import org.apache.coyote.BadRequestException;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
    private final JwtUtils jwtUtils;
    private final RoleRepository roleRepository;
    private final WorkspaceRepository workspaceRepository;
    private final WorkspaceMemberRepository workspaceMemberRepository;
    private final AuthenticationManager authenticationManager;
    private final ApplicationEventPublisher publisher;


    @Transactional
    public UserResponse createUser(CreateUserRequest createUserRequest) {

        if (userRepository.existsByEmail(createUserRequest.email())) {
            throw new EntityAlreadyExistsException("Email already exists");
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
                    return roleRepository.save(r);
                });

        role = this.ensureRoleHasPermissions(role, Set.of(permission));

        UserEntity user = new UserEntity();
        user.setUsername(createUserRequest.username());
        user.setEmail(createUserRequest.email());
        user.setPassword(this.passwordEncoder.encode(createUserRequest.password()));
        user.setOTP(this.otpUtils.generateOtp());
        user.setIsVerified(false);
        user.setRoles(Set.of(role));

        this.userRepository.save(user);

        this.publisher.publishEvent(new AuthCreatedEvent(user.getId(), user.getEmail(), user.getUsername(), user.getOTP()));

        WorkspaceEntity workspace = WorkspaceEntity.builder()
                .name("My Workspace")
                .description("Personal workspace for " + user.getUsername())
                .owner(user)
                .isDefault(true)
                .build();

        this.workspaceRepository.save(workspace);

        WorkspaceMemberEntity membership = WorkspaceMemberEntity.builder()
                .member(user)
                .workspace(workspace)
                .roles(Set.of(role))
                .build();

        this.workspaceMemberRepository.save(membership);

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

    public ConnectUserResponse connectUser(ConnectUserRequest request) {

        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.email(), request.password()));

        SecurityContextHolder.getContext().setAuthentication(authentication);

        Object principal = authentication.getPrincipal();
        if (!(principal instanceof CustomUserDetail userDetails)) {
            throw new UsernameNotFoundException("Authentication principal is not of expected type.");
        }

        String token = this.jwtUtils.generateToken(userDetails);

        return new ConnectUserResponse(token);

    }

    private RoleEntity ensureRoleHasPermissions(RoleEntity role, Set<PermissionEntity> permissions) {
        boolean updated = false;
        for (PermissionEntity permission : permissions) {
            if (!role.getPermissions().contains(permission)) {
                role.getPermissions().add(permission);
                updated = true;
            }
        }
        return updated ? roleRepository.save(role) : role;
    }


}
