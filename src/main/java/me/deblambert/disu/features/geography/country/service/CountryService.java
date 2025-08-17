package me.deblambert.disu.features.geography.country.service;

import lombok.RequiredArgsConstructor;
import me.deblambert.disu.features.geography.country.domain.dto.CountryResponse;
import me.deblambert.disu.features.geography.country.domain.mapper.CountryMapper;
import me.deblambert.disu.features.geography.country.repository.CountryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CountryService {

    private final CountryRepository countryRepository;
    private final CountryMapper countryMapper;

    public List<CountryResponse> findAll() {
        var countries = this.countryRepository.findAll();
        return countries.stream()
                .map(countryMapper::toDto)
                .toList();
    }

}
