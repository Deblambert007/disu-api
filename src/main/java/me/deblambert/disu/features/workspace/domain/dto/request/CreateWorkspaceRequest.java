package me.deblambert.disu.features.workspace.domain.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Builder;

@Builder
public record CreateWorkspaceRequest(
        @NotBlank(message = "Name is required")
        String name,

        @Size(max = 255, message = "Description cannot exceed 255 characters")
        String description
) {
}
