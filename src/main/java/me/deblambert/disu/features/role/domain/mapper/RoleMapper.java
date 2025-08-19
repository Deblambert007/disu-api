package me.deblambert.disu.features.role.domain.mapper;

import lombok.RequiredArgsConstructor;
import me.deblambert.disu.features.permission.domain.dto.PermissionResponse;
import me.deblambert.disu.features.permission.domain.mapper.PermissionMapper;
import me.deblambert.disu.features.role.domain.dto.RoleResponse;
import me.deblambert.disu.features.role.domain.entities.RoleEntity;
import org.springframework.stereotype.Component;

import java.util.Set;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class RoleMapper {

    private final PermissionMapper permissionMapper;

    public RoleResponse toDto(RoleEntity entity) {

        Set<PermissionResponse> permissions = entity.getPermissions()
                .stream()
                .map(permissionMapper::toDto)
                .collect(Collectors.toSet());

        return RoleResponse
                .builder()
                .id(entity.getId())
                .name(entity.getName())
                .description(entity.getDescription())
                .permissions(permissions)
                .build();
    }

}
