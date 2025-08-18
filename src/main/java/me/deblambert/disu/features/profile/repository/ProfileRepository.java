package me.deblambert.disu.features.profile.repository;

import me.deblambert.disu.features.profile.domain.entities.ProfileEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfileRepository extends JpaRepository<ProfileEntity, Long> {
}
