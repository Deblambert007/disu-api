package me.deblambert.disu.features.workspace.service;

import lombok.RequiredArgsConstructor;
import me.deblambert.disu.features.workspace.domain.dto.response.WorkspaceResponse;
import me.deblambert.disu.features.workspace.repository.WorkspaceRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class WorkspaceService {

    private final WorkspaceRepository workspaceRepository;

    public WorkspaceResponse findByName(String name) {
        return null;
    }

}
