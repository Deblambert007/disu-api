package me.deblambert.disu.features.geography.city.repository;

import me.deblambert.disu.features.geography.city.domain.dto.CityResponse;
import me.deblambert.disu.features.geography.city.domain.entities.CityEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface CityRepository extends JpaRepository<CityEntity, Long> {

    Optional<CityEntity> findByNameAndCountryId(String name, Long country);

    @Query("SELECT c FROM CityEntity c JOIN FETCH c.country WHERE c.country.id = :countryId")
    List<CityEntity> findAllByCountryId(@Param("countryId") Long countryId);


}
