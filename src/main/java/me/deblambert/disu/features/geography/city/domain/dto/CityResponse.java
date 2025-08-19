package me.deblambert.disu.features.geography.city.domain.dto;

import lombok.Builder;
import me.deblambert.disu.features.geography.country.domain.dto.CountryResponse;
import me.deblambert.disu.features.geography.country.domain.entities.CountryEntity;

@Builder
public record CityResponse(
        Long id,
        String name,
        CountryResponse country
) {
}
