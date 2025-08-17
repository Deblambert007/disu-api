package me.deblambert.disu.features.geography.country.domain.mapper;

import me.deblambert.disu.features.geography.country.domain.dto.CountryResponse;
import me.deblambert.disu.features.geography.country.domain.entities.CountryEntity;
import org.springframework.stereotype.Component;

@Component
public class CountryMapper {

    public CountryResponse toDto(CountryEntity entity) {
        return CountryResponse
                .builder()
                .id(entity.getId())
                .name(entity.getName())
                .build();
    }

}
