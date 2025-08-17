package me.deblambert.disu.features.geography.cli;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import me.deblambert.disu.features.geography.city.domain.entities.CityEntity;
import me.deblambert.disu.features.geography.city.repository.CityRepository;
import me.deblambert.disu.features.geography.cli.dto.GeographyDto;
import me.deblambert.disu.features.geography.country.domain.entities.CountryEntity;
import me.deblambert.disu.features.geography.country.repository.CountryRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.util.Set;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
//@Profile("dev")
public class GeographyDataSeeder implements CommandLineRunner {

    private final CountryRepository countryRepository;
    private final CityRepository cityRepository;
    private final ObjectMapper objectMapper;

    @Override
    public void run(String... args) throws Exception {

        InputStream stream = getClass().getClassLoader().getResourceAsStream("data/geography-data.json");

        if (stream == null) {
            throw new IllegalStateException("geography-data.json not found in classpath (resources folder)");
        }

        GeographyDto[] entries = objectMapper.readValue(stream, GeographyDto[].class);

        for (GeographyDto entry : entries) {

            String countryName = entry.name().trim();

            CountryEntity countryEntity = countryRepository.findByNameIgnoreCase(countryName)
                    .orElseGet(() -> {
                        CountryEntity newCountry = new CountryEntity();
                        newCountry.setName(countryName);
                        return countryRepository.save(newCountry);
                    });

            Long countryId = countryEntity.getId();

            // Récupérer toutes les villes déjà existantes pour ce pays (noms en minuscules pour comparer)
            Set<String> existingCities = cityRepository.findAllByCountryId(countryId).stream()
                    .map(city -> city.getName().trim().toLowerCase())
                    .collect(Collectors.toSet());

            for (String rawCityName : entry.cities()) {

                String cleanedCityName = rawCityName.trim();

                if (existingCities.contains(cleanedCityName.toLowerCase())) {
                    System.out.println("City already exists: " + cleanedCityName + " in country " + countryName);
                    continue;
                }

                // Ajouter la ville si elle n'existe pas encore
                try {
                    CityEntity city = new CityEntity();
                    city.setName(cleanedCityName);
                    city.setCountry(countryEntity);
                    cityRepository.save(city);
                    existingCities.add(cleanedCityName.toLowerCase()); // mise à jour locale
                    System.out.println("Inserted city: " + cleanedCityName + " in country " + countryName);
                } catch (DataIntegrityViolationException e) {
                    System.err.println("Duplicate city detected during save: " + cleanedCityName + " in country " + countryName);
                }
            }
        }

    }
}

