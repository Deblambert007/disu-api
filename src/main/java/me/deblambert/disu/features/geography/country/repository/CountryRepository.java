package me.deblambert.disu.features.geography.country.repository;

import me.deblambert.disu.features.geography.country.domain.entities.CountryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CountryRepository extends JpaRepository<CountryEntity, Long> {
    Optional<CountryEntity> findByName(String name);
    Optional<CountryEntity> findByNameIgnoreCase(String name);
}
