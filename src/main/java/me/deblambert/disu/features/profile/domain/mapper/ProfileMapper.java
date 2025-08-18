package me.deblambert.disu.features.profile.domain.mapper;

import me.deblambert.disu.features.geography.address.domain.dto.response.AddressResponse;
import me.deblambert.disu.features.geography.address.domain.entities.AddressEntity;
import me.deblambert.disu.features.profile.domain.dto.ProfileResponse;
import me.deblambert.disu.features.profile.domain.entities.ProfileEntity;
import org.springframework.stereotype.Component;

@Component
public class ProfileMapper {

    public ProfileResponse toDto(ProfileEntity entity) {

        AddressEntity address = entity.getAddress();

        return ProfileResponse
                .builder()
                .id(entity.getId())
                .firstname(entity.getFirstName())
                .lastname(entity.getLastName())
                .avatarUrl(entity.getAvatarUrl())
                .bio(entity.getBio())
                .phoneNumber(entity.getPhoneNumber())
                .address(
                        AddressResponse
                                .builder()
                                .id(address.getId())
                                .street(address.getStreet())
                                .postalCode(address.getPostalCode())
                                .country(address.getCountry())
                                .city(address.getCity())
                                .build()
                )
                .build();
    }

}
