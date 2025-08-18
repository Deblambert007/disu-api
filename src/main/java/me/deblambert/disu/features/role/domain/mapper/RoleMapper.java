package me.deblambert.disu.features.role.domain.mapper;

import me.deblambert.disu.features.permission.domain.dto.PermissionResponse;
import me.deblambert.disu.features.permission.domain.entities.PermissionEntity;
import me.deblambert.disu.features.role.domain.dto.RoleResponse;
import me.deblambert.disu.features.role.domain.entities.RoleEntity;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class RoleMapper {

    public RoleResponse toDto(RoleEntity entity) {

        return RoleResponse
                .builder()
                .id(entity.getId())
                .name(entity.getName())
                .description(entity.getDescription())
                .permissions(
                        entity.getPermissions()
                                .stream()
                                .map(p -> new PermissionResponse(
                                        p.getId(),
                                        p.getName(),
                                        p.getDescription()
                                ))
                                .collect(Collectors.toSet())
                )
                .build();
    }

}
