package me.deblambert.disu.features.workspace.services;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import me.deblambert.disu.common.exceptions.error.entity.EntityAlreadyExistsException;
import me.deblambert.disu.features.user.repository.UserRepository;
import me.deblambert.disu.features.workspace.domain.dto.request.CreateWorkspaceRequest;
import me.deblambert.disu.features.workspace.domain.dto.response.WorkspaceResponse;
import me.deblambert.disu.features.workspace.domain.entities.WorkspaceEntity;
import me.deblambert.disu.features.workspace.domain.mappers.WorkspaceMapper;
import me.deblambert.disu.features.workspace.repositories.WorkspaceRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WorkspaceService {

    private final WorkspaceRepository workspaceRepository;
    private final UserRepository userRepository;
    private final WorkspaceMapper workspaceMapper;

    public WorkspaceResponse findById(Long id, Long ownerId) {
        var workspace = this.workspaceRepository.findByIdAndOwnerId(id, ownerId)
                .orElseThrow(() -> new EntityNotFoundException("Workspace not found"));

        return this.workspaceMapper.toDto(workspace);
    }

    public List<WorkspaceResponse> findAll(Long ownerId) {
        var workspaces = this.workspaceRepository.findAllByOwnerId(ownerId);

        return workspaces.stream()
                .map(this.workspaceMapper::toDto)
                .toList();
    }

    @Transactional
    public WorkspaceResponse create(CreateWorkspaceRequest request, Long ownerId) {
        var isPresent = this.workspaceRepository.findByNameAndOwnerId(request.name(), ownerId);
        if (isPresent.isPresent()) {
            throw new EntityAlreadyExistsException("Workspace with the same name already exists");
        }

        var owner = this.userRepository.findById(ownerId)
                .orElseThrow(() -> new EntityNotFoundException("Owner not found"));

        WorkspaceEntity workspace = new WorkspaceEntity();
        workspace.setName(request.name().trim());
        workspace.setDescription(request.description());
        workspace.setOwner(owner);

        WorkspaceEntity saved = this.workspaceRepository.save(workspace);

        return this.workspaceMapper.toDto(saved);
    }

    @Transactional
    public WorkspaceResponse update(Long id, CreateWorkspaceRequest request, Long ownerId) {
        List<WorkspaceEntity> userWorkspaces = this.workspaceRepository.findAllByOwnerId(ownerId);

        WorkspaceEntity workspace = userWorkspaces.stream()
                .filter(ws -> ws.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new EntityNotFoundException("Workspace does not exist."));

        WorkspaceEntity defaultWorkspace = userWorkspaces.getFirst();
        if (defaultWorkspace.getId().equals(id)) {
            throw new IllegalStateException("You cannot modify your default workspace.");
        }

        this.workspaceRepository.findByNameAndOwnerId(request.name().trim(), ownerId)
                .filter(ws -> !ws.getId().equals(id))
                .ifPresent(ws -> {
                    throw new EntityAlreadyExistsException("Workspace with the same name already exists");
                });

        if (!request.name().isBlank()) {
            workspace.setName(request.name().trim());
        }

        if (request.description() != null && !request.description().isBlank()) {
            workspace.setDescription(request.description().trim());
        }

        WorkspaceEntity updated = this.workspaceRepository.save(workspace);
        return this.workspaceMapper.toDto(updated);
    }

    @Transactional
    public void delete(Long id, Long ownerId) {
        List<WorkspaceEntity> userWorkspaces = this.workspaceRepository.findAllByOwnerId(ownerId);

        WorkspaceEntity workspace = userWorkspaces.stream()
                .filter(ws -> ws.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new EntityNotFoundException("Workspace does not exist."));

        WorkspaceEntity defaultWorkspace = userWorkspaces.getFirst();
        if (defaultWorkspace.getId().equals(id)) {
            throw new IllegalStateException("You cannot delete your default workspace.");
        }

        this.workspaceRepository.delete(workspace);
    }

}
