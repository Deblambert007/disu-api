package me.deblambert.disu.features.geography.city.domain.mapper;

import lombok.RequiredArgsConstructor;
import me.deblambert.disu.features.geography.city.domain.dto.CityResponse;
import me.deblambert.disu.features.geography.city.domain.entities.CityEntity;
import me.deblambert.disu.features.geography.country.domain.entities.CountryEntity;
import me.deblambert.disu.features.geography.country.domain.mapper.CountryMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CityMapper {

    private final CountryMapper countryMapper;

    public CityResponse toDto(CityEntity entity) {

        CountryEntity country =  entity.getCountry();

        return CityResponse
                .builder()
                .id(entity.getId())
                .name(entity.getName())
                .country(countryMapper.toDto(country))
                .build();
    }

}
