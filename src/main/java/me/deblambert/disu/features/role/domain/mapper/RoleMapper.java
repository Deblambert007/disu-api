package me.deblambert.disu.features.role.domain.mapper;

import me.deblambert.disu.features.role.domain.dto.RoleResponse;
import me.deblambert.disu.features.role.domain.entities.RoleEntity;
import org.springframework.stereotype.Component;

@Component
public class RoleMapper {

    public RoleResponse toDto(RoleEntity entity) {
        return RoleResponse
                .builder()
                .id(entity.getId())
                .name(entity.getName())
                .description(entity.getDescription())
                .build();
    }

}
