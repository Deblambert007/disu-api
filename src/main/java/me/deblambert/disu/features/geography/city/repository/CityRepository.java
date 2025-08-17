package me.deblambert.disu.features.geography.city.repository;

import me.deblambert.disu.features.geography.city.domain.dto.CityResponse;
import me.deblambert.disu.features.geography.city.domain.entities.CityEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CityRepository extends JpaRepository<CityEntity, Long> {
    Optional<CityEntity> findByNameAndCountryId(String name, Long country);
    List<CityEntity> findAllByCountryId(Long countryId);

}
