package me.deblambert.disu.features.user.domain.dto.response;

import lombok.Builder;
import me.deblambert.disu.features.profile.domain.dto.response.ProfileResponse;
import me.deblambert.disu.features.role.domain.dto.RoleResponse;
import me.deblambert.disu.features.workspace.domain.dto.response.WorkspaceMemberResponse;
import me.deblambert.disu.features.workspace.domain.entities.WorkspaceMemberEntity;

import java.util.List;

@Builder
public record UserResponse(
        Long id,
        ProfileResponse profile,
        String username,
        String email,
        Boolean isVerified,
        List<RoleResponse> roles,
        List<WorkspaceMemberResponse> memberships
) {
}
