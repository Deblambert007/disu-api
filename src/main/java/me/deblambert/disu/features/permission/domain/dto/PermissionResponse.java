package me.deblambert.disu.features.permission.domain.dto;

import lombok.Builder;

@Builder
public record PermissionResponse(
        Long id,
        String name,
        String description
) {
}
