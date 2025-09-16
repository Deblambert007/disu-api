package me.deblambert.disu.features.workspace.repositories;

import me.deblambert.disu.features.workspace.domain.entities.WorkspaceInvitationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkspaceInvitationRepository extends JpaRepository<WorkspaceInvitationEntity, Long> {
}
