package me.deblambert.disu.features.workspace.domain.dto.response;

import lombok.Builder;

@Builder
public record WorkspaceMemberResponse(
        Long id,
        Long memberId,
        Long workspaceId
) {
}
