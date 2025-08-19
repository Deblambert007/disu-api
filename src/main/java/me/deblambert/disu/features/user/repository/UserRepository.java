package me.deblambert.disu.features.user.repository;

import me.deblambert.disu.features.user.domain.entities.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
}
