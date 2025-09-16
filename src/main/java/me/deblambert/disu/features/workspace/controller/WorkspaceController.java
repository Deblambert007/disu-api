package me.deblambert.disu.features.workspace.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import me.deblambert.disu.config.security.auth.entity.CustomUserDetail;
import me.deblambert.disu.features.workspace.domain.dto.request.CreateWorkspaceRequest;
import me.deblambert.disu.features.workspace.domain.dto.request.InviteMemberRequest;
import me.deblambert.disu.features.workspace.domain.dto.response.WorkspaceInvitationResponse;
import me.deblambert.disu.features.workspace.domain.dto.response.WorkspaceMemberResponse;
import me.deblambert.disu.features.workspace.domain.dto.response.WorkspaceResponse;
import me.deblambert.disu.features.workspace.services.WorkspaceService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
@RequiredArgsConstructor
@PreAuthorize("isAuthenticated()")
public class WorkspaceController {

    private final WorkspaceService workspaceService;

    @QueryMapping
    public WorkspaceResponse workspaceById(@Argument Long id, @AuthenticationPrincipal CustomUserDetail userDetail) {
        return this.workspaceService.findById(id, userDetail.user().getId());
    }

    @QueryMapping
    public List<WorkspaceResponse> workspaces(@AuthenticationPrincipal CustomUserDetail userDetail) {
        return this.workspaceService.findAll(userDetail.user().getId());
    }

    @MutationMapping
    public WorkspaceResponse createWorkspace(@Valid @Argument("createWorkspace") CreateWorkspaceRequest request, @AuthenticationPrincipal CustomUserDetail userDetail) {
        return this.workspaceService.create(request, userDetail.user().getId());
    }

    @MutationMapping
    public WorkspaceResponse updateWorkspace(@Argument Long id, @Argument("updateWorkspace") CreateWorkspaceRequest request, @AuthenticationPrincipal CustomUserDetail userDetail) {
        return this.workspaceService.update(id, request, userDetail.user().getId());
    }

    @MutationMapping
    public Boolean deleteWorkspace(@Argument Long id, @AuthenticationPrincipal CustomUserDetail userDetail) {
        this.workspaceService.delete(id, userDetail.user().getId());
        return true;
    }

    @MutationMapping
    public WorkspaceInvitationResponse inviteMemberToWorkspace(@Argument("inviteMember") InviteMemberRequest request, @AuthenticationPrincipal CustomUserDetail userDetail) {
        return this.workspaceService.inviteMemberToWorkspace(request, userDetail.user().getId());
    }

    @MutationMapping
    public WorkspaceInvitationResponse acceptWorkspaceInvitation(@Argument("invitationId") Long invitationId, @AuthenticationPrincipal CustomUserDetail userDetail) {
        return this.workspaceService.acceptWorkspaceInvitation(invitationId, userDetail.user().getId());
    }

    @QueryMapping
    public List<WorkspaceMemberResponse> workspaceMembers(
            @Argument Long workspaceId,
            @AuthenticationPrincipal CustomUserDetail userDetail) {
        return workspaceService.workspaceMembers(workspaceId, userDetail.user().getId());
    }


}
