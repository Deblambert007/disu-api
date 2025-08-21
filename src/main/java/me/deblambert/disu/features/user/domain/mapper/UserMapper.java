package me.deblambert.disu.features.user.domain.mapper;

import lombok.RequiredArgsConstructor;
import me.deblambert.disu.features.profile.domain.entities.ProfileEntity;
import me.deblambert.disu.features.profile.domain.mapper.ProfileMapper;
import me.deblambert.disu.features.role.domain.dto.RoleResponse;
import me.deblambert.disu.features.role.domain.mapper.RoleMapper;
import me.deblambert.disu.features.user.domain.dto.response.UserResponse;
import me.deblambert.disu.features.user.domain.entities.UserEntity;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class UserMapper {

    private final ProfileMapper profileMapper;
    private final RoleMapper roleMapper;

    public UserResponse toDto(UserEntity entity) {

        ProfileEntity profile = entity.getProfile();
        List<RoleResponse> roles = entity
                .getRoles()
                .stream()
                .map(roleMapper::toDto)
                .toList();

        return UserResponse
                .builder()
                .id(entity.getId())
                .profile(profileMapper.toDto(profile))
                .username(entity.getUsername())
                .email(entity.getEmail())
                .isVerified(entity.getIsVerified())
                .roles(roles)
                .build();
    }

}
