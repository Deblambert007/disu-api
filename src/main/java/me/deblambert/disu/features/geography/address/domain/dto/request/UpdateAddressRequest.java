package me.deblambert.disu.features.geography.address.domain.dto.request;

import jakarta.validation.constraints.Size;

public record UpdateAddressRequest(
        @Size(max = 100)
        String street,

        @Size(max = 15)
        String postalCode
) {
}
