package me.deblambert.disu.features.permission.repository;

import me.deblambert.disu.features.permission.domain.entities.PermissionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PermissionRepository extends JpaRepository<PermissionEntity, Long> {
    Optional<PermissionEntity> findByName(String defaultPermission);
}
