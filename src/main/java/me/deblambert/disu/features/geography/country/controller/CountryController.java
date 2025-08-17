package me.deblambert.disu.features.geography.country.controller;

import lombok.RequiredArgsConstructor;
import me.deblambert.disu.features.geography.country.domain.dto.CountryResponse;
import me.deblambert.disu.features.geography.country.service.CountryService;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class CountryController {

    private final CountryService countryService;

    @QueryMapping
    public List<CountryResponse> getCountries() {
        return this.countryService.findAll();
    }

}
