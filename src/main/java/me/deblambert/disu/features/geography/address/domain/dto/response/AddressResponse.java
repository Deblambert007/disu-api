package me.deblambert.disu.features.geography.address.domain.dto.response;

import lombok.Builder;
import me.deblambert.disu.features.geography.city.domain.dto.CityResponse;
import me.deblambert.disu.features.geography.city.domain.entities.CityEntity;
import me.deblambert.disu.features.geography.country.domain.dto.CountryResponse;
import me.deblambert.disu.features.geography.country.domain.entities.CountryEntity;

@Builder
public record AddressResponse(
        Long id,
        String street,
        String postalCode,
        CountryResponse country,
        CityResponse city
) {
}
