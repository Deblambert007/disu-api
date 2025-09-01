package me.deblambert.disu.features.workspace.domain.dto.response;

import lombok.Builder;

@Builder
public record WorkspaceResponse(
        Long id,
        String name,
        String description,
        Long ownerId
) {
}
