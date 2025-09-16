package me.deblambert.disu.features.workspace.domain.dto.request;

public record InviteMemberRequest(
        Long workspaceId,
        String userEmail,
        Long roleId
) {
}
