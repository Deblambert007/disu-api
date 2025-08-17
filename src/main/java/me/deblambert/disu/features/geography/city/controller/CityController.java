package me.deblambert.disu.features.geography.city.controller;

import lombok.RequiredArgsConstructor;
import me.deblambert.disu.features.geography.city.domain.dto.CityResponse;
import me.deblambert.disu.features.geography.city.service.CityService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class CityController {

    private final CityService cityService;

    @QueryMapping
    public List<CityResponse> getCitiesByCountryId(@Argument Long countryId) {
        return this.cityService.findAllByCountryId(countryId);
    }

}
