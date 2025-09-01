package me.deblambert.disu.features.user.domain.mapper;

import lombok.RequiredArgsConstructor;
import me.deblambert.disu.features.profile.domain.entities.ProfileEntity;
import me.deblambert.disu.features.profile.domain.mapper.ProfileMapper;
import me.deblambert.disu.features.role.domain.dto.RoleResponse;
import me.deblambert.disu.features.role.domain.mapper.RoleMapper;
import me.deblambert.disu.features.user.domain.dto.response.UserResponse;
import me.deblambert.disu.features.user.domain.entities.UserEntity;
import me.deblambert.disu.features.workspace.domain.dto.response.WorkspaceMemberResponse;
import me.deblambert.disu.features.workspace.domain.entities.WorkspaceMemberEntity;
import me.deblambert.disu.features.workspace.domain.mapper.WorkspaceMemberMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class UserMapper {

    private final ProfileMapper profileMapper;
    private final RoleMapper roleMapper;
    private final WorkspaceMemberMapper workspaceMemberMapper;

    public UserResponse toDto(UserEntity entity) {

        ProfileEntity profile = entity.getProfile();

        List<RoleResponse> roles = entity
                .getRoles()
                .stream()
                .map(roleMapper::toDto)
                .toList();

        List<WorkspaceMemberResponse> memberships = entity
                .getMemberships()
                .stream()
                .map(workspaceMemberMapper::toDto)
                .toList();

        return UserResponse
                .builder()
                .id(entity.getId())
                .profile(profileMapper.toDto(profile))
                .username(entity.getUsername())
                .email(entity.getEmail())
                .isVerified(entity.getIsVerified())
                .roles(roles)
                .memberships(memberships)
                .build();

    }

}
