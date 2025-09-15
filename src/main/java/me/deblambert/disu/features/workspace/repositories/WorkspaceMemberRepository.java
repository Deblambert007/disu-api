package me.deblambert.disu.features.workspace.repositories;

import me.deblambert.disu.features.workspace.domain.entities.WorkspaceMemberEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkspaceMemberRepository extends JpaRepository<WorkspaceMemberEntity, Long> {
}
