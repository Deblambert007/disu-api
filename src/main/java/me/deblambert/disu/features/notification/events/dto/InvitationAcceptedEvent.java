package me.deblambert.disu.features.notification.events.dto;

public record InvitationAcceptedEvent(
        Long workspaceId,
        Long newMemberId
) {
}
