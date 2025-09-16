package me.deblambert.disu.features.workspace.domain.dto.response;

import lombok.Builder;

@Builder
public record WorkspaceInvitationResponse(
        Long id,
        Long workspaceId,
        Long invitedUserId,
        Long roleId,
        String status
) {
}
