package me.deblambert.disu.features.role.repository;

import me.deblambert.disu.features.role.domain.entities.RoleEntity;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<RoleEntity, Long> {

    @EntityGraph(attributePaths = {"permissions"})
    Optional<RoleEntity> findByName(String owner);

}
