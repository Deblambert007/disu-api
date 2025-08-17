package me.deblambert.disu.features.geography.country.domain.dto;

import lombok.Builder;

@Builder
public record CountryResponse(
        Long id,
        String name
) {
}
