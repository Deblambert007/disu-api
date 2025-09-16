package me.deblambert.disu.features.workspace.domain.mappers;

import me.deblambert.disu.features.workspace.domain.dto.response.WorkspaceInvitationResponse;
import me.deblambert.disu.features.workspace.domain.entities.WorkspaceInvitationEntity;
import org.springframework.stereotype.Component;

@Component
public class WorkspaceInvitationMapper {

    public WorkspaceInvitationResponse toDto(WorkspaceInvitationEntity entity) {
        return WorkspaceInvitationResponse.builder()
                .id(entity.getId())
                .workspaceId(entity.getWorkspace().getId())
                .invitedUserId(entity.getInvitedUser().getId())
                .roleId(entity.getRole().getId())
                .status(entity.getStatus())
                .build();
    }

}
