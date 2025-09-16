package me.deblambert.disu.features.workspace.repositories;

import me.deblambert.disu.features.workspace.domain.entities.WorkspaceMemberEntity;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface WorkspaceMemberRepository extends JpaRepository<WorkspaceMemberEntity, Long> {
    boolean existsByWorkspaceIdAndMemberId(Long id, Long memberId);

    @EntityGraph(attributePaths = {"member", "roles"})
    @Query("SELECT wm FROM WorkspaceMemberEntity wm WHERE wm.workspace.id = :workspaceId AND wm.workspace.owner.id = :ownerId")
    List<WorkspaceMemberEntity> findAllByWorkspaceIdAndOwnerId(@Param("workspaceId") Long workspaceId, @Param("ownerId") Long ownerId);

    @EntityGraph(attributePaths = {"member", "roles"})
    @Query("SELECT wm FROM WorkspaceMemberEntity wm WHERE wm.workspace.id = :workspaceId")
    List<WorkspaceMemberEntity> findAllByWorkspaceId(@Param("workspaceId") Long workspaceId);

}

