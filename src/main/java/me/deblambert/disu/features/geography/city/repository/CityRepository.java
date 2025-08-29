package me.deblambert.disu.features.geography.city.repository;

import me.deblambert.disu.features.geography.city.domain.entities.CityEntity;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CityRepository extends JpaRepository<CityEntity, Long> {

    @EntityGraph(attributePaths = {"country"})
    List<CityEntity> findAllByCountryId(Long countryId);

}
