package me.deblambert.disu.features.role.repository;

import me.deblambert.disu.features.role.domain.entities.RoleEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<RoleEntity, Long> {
}
