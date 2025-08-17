package me.deblambert.disu.features.geography.city.domain.mapper;

import me.deblambert.disu.features.geography.city.domain.dto.CityResponse;
import me.deblambert.disu.features.geography.city.domain.entities.CityEntity;
import org.springframework.stereotype.Component;

@Component
public class CityMapper {

    public CityResponse toDto(CityEntity entity) {
        return CityResponse
                .builder()
                .id(entity.getId())
                .name(entity.getName())
                .country(entity.getCountry())
                .build();
    }

}
