package me.deblambert.disu.features.role.domain.dto;

import lombok.Builder;

@Builder
public record RoleResponse(
        Long id,
        String name,
        String description
) {
}
