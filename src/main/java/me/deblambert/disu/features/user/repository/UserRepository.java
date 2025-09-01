package me.deblambert.disu.features.user.repository;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import me.deblambert.disu.features.user.domain.entities.UserEntity;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity, Long> {

    @EntityGraph(attributePaths = {
            "profile",
            "profile.address",
            "roles",
            "roles.permissions"
    })
    UserEntity findByUsername(@NotBlank(message = "Username is required!") @Email(message = "Username must be valid") String username);

    @EntityGraph(attributePaths = {
            "profile",
            "profile.address",
            "roles",
            "roles.permissions"
    })
    Optional<UserEntity> findByEmail(@NotBlank(message = "Email is required!") @Email(message = "Email must be valid") String email);

    boolean existsByEmail(@NotBlank(message = "Email is required!") @Email(message = "Email must be valid") String email);

}
