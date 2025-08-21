package me.deblambert.disu.features.profile.domain.mapper;

import lombok.RequiredArgsConstructor;
import me.deblambert.disu.features.geography.address.domain.dto.response.AddressResponse;
import me.deblambert.disu.features.geography.address.domain.entities.AddressEntity;
import me.deblambert.disu.features.geography.address.domain.mapper.AddressMapper;
import me.deblambert.disu.features.profile.domain.dto.ProfileResponse;
import me.deblambert.disu.features.profile.domain.entities.ProfileEntity;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ProfileMapper {

    private final AddressMapper addressMapper;

    public ProfileResponse toDto(ProfileEntity entity) {

        if (entity == null) {
            return null;
        }

        AddressEntity address = entity.getAddress();

        return ProfileResponse
                .builder()
                .id(entity.getId())
                .firstname(entity.getFirstname())
                .lastname(entity.getLastname())
                .avatarUrl(entity.getAvatarUrl())
                .bio(entity.getBio())
                .phoneNumber(entity.getPhoneNumber())
                .address(addressMapper.toDto(address))
                .build();
    }

}
