package me.deblambert.disu.features.geography.address.domain.mapper;

import lombok.RequiredArgsConstructor;
import me.deblambert.disu.features.geography.address.domain.dto.response.AddressResponse;
import me.deblambert.disu.features.geography.address.domain.entities.AddressEntity;
import me.deblambert.disu.features.geography.city.domain.entities.CityEntity;
import me.deblambert.disu.features.geography.city.domain.mapper.CityMapper;
import me.deblambert.disu.features.geography.country.domain.entities.CountryEntity;
import me.deblambert.disu.features.geography.country.domain.mapper.CountryMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AddressMapper {

    private final CountryMapper countryMapper;
    private final CityMapper cityMapper;

    public AddressResponse toDto(AddressEntity entity) {

        CountryEntity country =  entity.getCountry();
        CityEntity city =  entity.getCity();

        return AddressResponse
                .builder()
                .id(entity.getId())
                .street(entity.getStreet())
                .postalCode(entity.getPostalCode())
                .country(countryMapper.toDto(country))
                .city(cityMapper.toDto(city))
                .build();
    }

}
