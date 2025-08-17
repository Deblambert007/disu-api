package me.deblambert.disu.features.geography.address.domain.mapper;

import me.deblambert.disu.features.geography.address.domain.dto.response.AddressResponse;
import me.deblambert.disu.features.geography.address.domain.entities.AddressEntity;
import org.springframework.stereotype.Component;

@Component
public class AddressMapper {

    public AddressResponse toDto(AddressEntity entity) {
        return AddressResponse
                .builder()
                .id(entity.getId())
                .street(entity.getStreet())
                .postalCode(entity.getPostalCode())
                .city(entity.getCity())
                .build();
    }

}
