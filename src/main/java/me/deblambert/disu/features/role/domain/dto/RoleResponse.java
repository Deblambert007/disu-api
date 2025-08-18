package me.deblambert.disu.features.role.domain.dto;

import lombok.Builder;
import me.deblambert.disu.features.permission.domain.dto.PermissionResponse;

import java.util.Set;

@Builder
public record RoleResponse(
        Long id,
        String name,
        String description,
        Set<PermissionResponse> permissions
) {
}
