package me.deblambert.disu.features.workspace.domain.mappers;

import lombok.RequiredArgsConstructor;
import me.deblambert.disu.features.role.domain.mapper.RoleMapper;
import me.deblambert.disu.features.workspace.domain.dto.response.WorkspaceMemberResponse;
import me.deblambert.disu.features.workspace.domain.entities.WorkspaceMemberEntity;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class WorkspaceMemberMapper {

    private final RoleMapper roleMapper;

    public WorkspaceMemberResponse toDto(WorkspaceMemberEntity entity) {

        if (entity == null) return null;

        var roles = entity.getRoles()
                .stream()
                .map(roleMapper::toDto)
                .toList();

        return WorkspaceMemberResponse.builder()
                .id(entity.getId())
                .memberId(entity.getMember().getId())
                .workspaceId(entity.getWorkspace().getId())
                .roles(roles)
                .build();

    }

}
