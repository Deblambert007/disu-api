package me.deblambert.disu.features.geography.cli.dto;

import java.util.List;

public record GeographyDto(
        String name,
        List<String> cities
) {
}
