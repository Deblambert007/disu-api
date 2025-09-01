package me.deblambert.disu.features.workspace.controller;

import lombok.RequiredArgsConstructor;
import me.deblambert.disu.features.workspace.repository.WorkspaceRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
@PreAuthorize("isAuthenticated()")
public class WorkspaceController {

    private final WorkspaceRepository workspaceRepository;

}
