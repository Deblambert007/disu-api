package me.deblambert.disu.features.workspace.repositories;

import jakarta.validation.constraints.NotNull;
import me.deblambert.disu.features.workspace.domain.entities.WorkspaceEntity;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface WorkspaceRepository extends JpaRepository<WorkspaceEntity, Long> {

    @EntityGraph(attributePaths = {"owner"})
    Optional<WorkspaceEntity> findByName(String name);

    @EntityGraph(attributePaths = {"owner"})
    Optional<WorkspaceEntity>  findByIdAndOwnerId(@NotNull Long id, @NotNull Long ownerId);

    @EntityGraph(attributePaths = {"owner"})
    Optional<WorkspaceEntity>  findByNameAndOwnerId(@NotNull String name, @NotNull Long ownerId);

    @EntityGraph(attributePaths = {"owner"})
    List<WorkspaceEntity> findAllByOwnerId(Long OwnerId);

}
