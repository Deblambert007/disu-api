package me.deblambert.disu.features.workspace.repository;

import me.deblambert.disu.features.workspace.domain.entities.WorkspaceEntity;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface WorkspaceRepository extends JpaRepository<WorkspaceEntity, Long> {

    @EntityGraph(attributePaths = {"owner"})
    Optional<WorkspaceEntity> findByName(String name);

}
