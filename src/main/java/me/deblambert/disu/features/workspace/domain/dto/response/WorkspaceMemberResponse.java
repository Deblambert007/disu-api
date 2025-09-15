package me.deblambert.disu.features.workspace.domain.dto.response;

import lombok.Builder;
import me.deblambert.disu.features.role.domain.dto.RoleResponse;

import java.util.List;

@Builder
public record WorkspaceMemberResponse(
        Long id,
        Long memberId,
        Long workspaceId,
        List<RoleResponse> roles
) {
}
