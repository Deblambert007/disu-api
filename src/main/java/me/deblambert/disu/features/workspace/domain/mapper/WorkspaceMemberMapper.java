package me.deblambert.disu.features.workspace.domain.mapper;

import me.deblambert.disu.features.workspace.domain.dto.response.WorkspaceMemberResponse;
import me.deblambert.disu.features.workspace.domain.entities.WorkspaceMemberEntity;
import org.springframework.stereotype.Component;

@Component
public class WorkspaceMemberMapper {

    public WorkspaceMemberResponse toDto(WorkspaceMemberEntity entity) {

        if (entity == null) return null;

        return WorkspaceMemberResponse.builder()
                .id(entity.getId())
                .memberId(entity.getId())
                .workspaceId(entity.getId())
                .build();

    }

}
