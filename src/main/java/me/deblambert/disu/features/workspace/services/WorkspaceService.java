package me.deblambert.disu.features.workspace.services;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import me.deblambert.disu.common.exceptions.error.entity.EntityAlreadyExistsException;
import me.deblambert.disu.common.utils.mail.MailUtils;
import me.deblambert.disu.features.notification.events.dto.InvitationAcceptedEvent;
import me.deblambert.disu.features.role.repository.RoleRepository;
import me.deblambert.disu.features.user.repository.UserRepository;
import me.deblambert.disu.features.workspace.domain.dto.request.CreateWorkspaceRequest;
import me.deblambert.disu.features.workspace.domain.dto.request.InviteMemberRequest;
import me.deblambert.disu.features.workspace.domain.dto.response.WorkspaceInvitationResponse;
import me.deblambert.disu.features.workspace.domain.dto.response.WorkspaceMemberResponse;
import me.deblambert.disu.features.workspace.domain.dto.response.WorkspaceResponse;
import me.deblambert.disu.features.workspace.domain.entities.WorkspaceEntity;
import me.deblambert.disu.features.workspace.domain.entities.WorkspaceInvitationEntity;
import me.deblambert.disu.features.workspace.domain.entities.WorkspaceMemberEntity;
import me.deblambert.disu.features.workspace.domain.mappers.WorkspaceInvitationMapper;
import me.deblambert.disu.features.workspace.domain.mappers.WorkspaceMapper;
import me.deblambert.disu.features.workspace.domain.mappers.WorkspaceMemberMapper;
import me.deblambert.disu.features.workspace.repositories.WorkspaceInvitationRepository;
import me.deblambert.disu.features.workspace.repositories.WorkspaceMemberRepository;
import me.deblambert.disu.features.workspace.repositories.WorkspaceRepository;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class WorkspaceService {

    private final WorkspaceRepository workspaceRepository;
    private final UserRepository userRepository;
    private final WorkspaceMapper workspaceMapper;
    private final RoleRepository roleRepository;
    private final WorkspaceMemberRepository workspaceMemberRepository;
    private final WorkspaceMemberMapper workspaceMemberMapper;
    private final MailUtils mailUtils;
    private final WorkspaceInvitationRepository workspaceInvitationRepository;
    private final WorkspaceInvitationMapper workspaceInvitationMapper;
    private final ApplicationEventPublisher applicationEventPublisher;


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

        WorkspaceEntity defaultWorkspace = userWorkspaces.stream()
                .filter(WorkspaceEntity::isDefault)
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("Default workspace not found"));

        if (defaultWorkspace.getId().equals(id)) {
            throw new IllegalStateException("You cannot update/delete your default workspace.");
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

        WorkspaceEntity defaultWorkspace = userWorkspaces.stream()
                .filter(WorkspaceEntity::isDefault)
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("Default workspace not found"));

        if (defaultWorkspace.getId().equals(id)) {
            throw new IllegalStateException("You cannot update/delete your default workspace.");
        }

        this.workspaceRepository.delete(workspace);
    }

    @Transactional
    public WorkspaceInvitationResponse inviteMemberToWorkspace(InviteMemberRequest request, Long ownerId) {
        var workspace = this.workspaceRepository
                .findByIdAndOwnerId(request.workspaceId(), ownerId)
                .orElseThrow(() -> new EntityNotFoundException("Workspace not found"));

        var member = this.userRepository.findByEmail(request.userEmail())
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        boolean alreadyMember = this.workspaceMemberRepository.existsByWorkspaceIdAndMemberId(workspace.getId(), member.getId());
        if (alreadyMember) {
            throw new IllegalStateException("User is already a member of this workspace");
        }

        var role = this.roleRepository.findById(request.roleId())
                .orElseThrow(() -> new EntityNotFoundException("Role not found"));

        var invitation = WorkspaceInvitationEntity.builder()
                .workspace(workspace)
                .invitedUser(member)
                .role(role)
                .status("PENDING")
                .build();

        this.workspaceInvitationRepository.save(invitation);

        this.mailUtils.sendWorkspaceInvitationEmail(member.getEmail(), member.getUsername(), workspace.getName(), invitation.getId());

        return this.workspaceInvitationMapper.toDto(invitation);
    }

    @Transactional
    public WorkspaceInvitationResponse acceptWorkspaceInvitation(Long invitationId, Long userId) {
        var invitation = this.workspaceInvitationRepository.findById(invitationId)
                .orElseThrow(() -> new EntityNotFoundException("Invitation not found"));

        if (!invitation.getInvitedUser().getId().equals(userId)) {
            throw new EntityNotFoundException("This invitation is not for this user");
        }

        if (!"PENDING".equals(invitation.getStatus())) {
            throw new EntityAlreadyExistsException("Invitation already handled");
        }

        var workspaceMember = WorkspaceMemberEntity.builder()
                .workspace(invitation.getWorkspace())
                .member(invitation.getInvitedUser())
                .roles(Set.of(invitation.getRole()))
                .build();

        this.workspaceMemberRepository.save(workspaceMember);

        invitation.setStatus("ACCEPTED");
        this.workspaceInvitationRepository.save(invitation);

        applicationEventPublisher.publishEvent(
                new InvitationAcceptedEvent(invitation.getWorkspace().getId(), invitation.getInvitedUser().getId())
        );

        return this.workspaceInvitationMapper.toDto(invitation);
    }

    @Transactional(readOnly = true)
    public List<WorkspaceMemberResponse> workspaceMembers(Long workspaceId, Long userId) {
        WorkspaceEntity workspace = workspaceRepository.findById(workspaceId)
                .filter(ws -> ws.getOwner().getId().equals(userId) ||
                        ws.getMembers().stream()
                                .anyMatch(m -> m.getMember().getId().equals(userId)))
                .orElseThrow(() -> new EntityNotFoundException("Workspace not found"));

        List<WorkspaceMemberEntity> members = workspaceMemberRepository.findAllByWorkspaceId(workspace.getId());

        return members.stream()
                .map(workspaceMemberMapper::toDto)
                .toList();
    }


}
