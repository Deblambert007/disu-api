package me.deblambert.disu.features.profile.domain.dto.response;

import lombok.Builder;
import me.deblambert.disu.features.geography.address.domain.dto.response.AddressResponse;

@Builder
public record ProfileResponse(
        Long id,
        String firstname,
        String lastname,
        String avatarUrl,
        String bio,
        String phoneNumber,
        AddressResponse address
) {
}
