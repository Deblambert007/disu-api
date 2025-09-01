package me.deblambert.disu.features.workspace.domain.mapper;

import me.deblambert.disu.features.workspace.domain.dto.response.WorkspaceResponse;
import me.deblambert.disu.features.workspace.domain.entities.WorkspaceEntity;
import org.springframework.stereotype.Component;

@Component
public class WorkspaceMapper {

    public WorkspaceResponse toDto(WorkspaceEntity entity) {

        if(entity == null) return null;

        var owner = entity.getOwner();

        return WorkspaceResponse.builder()
                .id(entity.getId())
                .name(entity.getName())
                .description(entity.getDescription())
                .ownerId(owner.getId())
                .build();

    }

}
