package me.deblambert.disu.features.permission.domain.mapper;

import me.deblambert.disu.features.permission.domain.dto.PermissionResponse;
import me.deblambert.disu.features.permission.domain.entities.PermissionEntity;
import org.springframework.stereotype.Component;

@Component
public class PermissionMapper {

    public PermissionResponse toDto(PermissionEntity entity) {
        return PermissionResponse
                .builder()
                .id(entity.getId())
                .name(entity.getName())
                .description(entity.getDescription())
                .build();
    }

}
