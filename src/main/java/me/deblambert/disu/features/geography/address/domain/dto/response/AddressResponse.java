package me.deblambert.disu.features.geography.address.domain.dto.response;

import lombok.Builder;
import me.deblambert.disu.features.geography.city.domain.entities.CityEntity;
import me.deblambert.disu.features.geography.country.domain.entities.CountryEntity;

@Builder
public record AddressResponse(
        Long id,
        String street,
        String postalCode,
        CountryEntity country,
        CityEntity city
) {
}
