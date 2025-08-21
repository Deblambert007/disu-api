package me.deblambert.disu.features.geography.country.controller;

import lombok.RequiredArgsConstructor;
import me.deblambert.disu.features.geography.country.domain.dto.CountryResponse;
import me.deblambert.disu.features.geography.country.service.CountryService;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class CountryController {

    private final CountryService countryService;

    @QueryMapping
    @PreAuthorize("isAuthenticated()")
    public List<CountryResponse> countries() {
        return this.countryService.findAll();
    }

}
