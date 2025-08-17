package me.deblambert.disu.features.geography.city.service;

import lombok.RequiredArgsConstructor;
import me.deblambert.disu.features.geography.city.domain.dto.CityResponse;
import me.deblambert.disu.features.geography.city.domain.mapper.CityMapper;
import me.deblambert.disu.features.geography.city.repository.CityRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CityService {

    private final CityRepository cityRepository;
    private final CityMapper  cityMapper;

    public List<CityResponse> findAllByCountryId(Long countryId) {
        var cities = this.cityRepository.findAllByCountryId(countryId);
        return cities.stream()
                .map(cityMapper::toDto)
                .toList();
    }
}
