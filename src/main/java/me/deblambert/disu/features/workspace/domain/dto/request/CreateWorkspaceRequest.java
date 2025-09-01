package me.deblambert.disu.features.workspace.domain.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
public record CreateWorkspaceRequest(
        @NotNull(message = "Name is required")
        String name,

        String description
) {
}
