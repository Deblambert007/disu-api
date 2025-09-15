package me.deblambert.disu.features.workspace.domain.dto.response;

import lombok.Builder;
import me.deblambert.disu.features.user.domain.dto.response.UserResponse;

@Builder
public record WorkspaceResponse(
        Long id,
        String name,
        String description,
        Long ownerId
) {
}
