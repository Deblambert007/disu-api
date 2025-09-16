package me.deblambert.disu.features.workspace.domain.mappers;

import lombok.RequiredArgsConstructor;
import me.deblambert.disu.features.user.domain.mapper.UserMapper;
import me.deblambert.disu.features.workspace.domain.dto.response.WorkspaceResponse;
import me.deblambert.disu.features.workspace.domain.entities.WorkspaceEntity;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class WorkspaceMapper {

    private final UserMapper userMapper;

    public WorkspaceResponse toDto(WorkspaceEntity entity) {

        if(entity == null) return null;

        return WorkspaceResponse.builder()
                .id(entity.getId())
                .name(entity.getName())
                .description(entity.getDescription())
                .ownerId(entity.getOwner().getId())
                .build();
    }

}
