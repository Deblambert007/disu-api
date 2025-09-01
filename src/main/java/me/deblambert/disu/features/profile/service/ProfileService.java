package me.deblambert.disu.features.profile.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import me.deblambert.disu.features.geography.address.domain.entities.AddressEntity;
import me.deblambert.disu.features.geography.city.domain.entities.CityEntity;
import me.deblambert.disu.features.geography.city.repository.CityRepository;
import me.deblambert.disu.features.geography.country.domain.entities.CountryEntity;
import me.deblambert.disu.features.geography.country.repository.CountryRepository;
import me.deblambert.disu.features.profile.domain.dto.request.CreateProfileRequest;
import me.deblambert.disu.features.profile.domain.dto.response.ProfileResponse;
import me.deblambert.disu.features.profile.domain.entities.ProfileEntity;
import me.deblambert.disu.features.profile.domain.mapper.ProfileMapper;
import me.deblambert.disu.features.profile.repository.ProfileRepository;
import me.deblambert.disu.features.user.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ProfileService {

    private final ProfileRepository profileRepository;
    private final ProfileMapper profileMapper;
    private final CountryRepository countryRepository;
    private final CityRepository cityRepository;
    private final UserRepository userRepository;

    @Transactional
    public ProfileResponse upsertProfile(CreateProfileRequest request) {

        var user = userRepository.findByEmail(getCurrentUserEmail())
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        var country = countryRepository.findById(request.countryId())
                .orElseThrow(() -> new EntityNotFoundException("Country not found"));

        var city = cityRepository.findById(request.cityId())
                .orElseThrow(() -> new EntityNotFoundException("City not found"));

        ProfileEntity profile = user.getProfile();

        if (profile == null) {

            profile = ProfileEntity.builder()
                    .firstname(request.firstname())
                    .lastname(request.lastname())
                    .avatarUrl(request.avatarUrl())
                    .bio(request.bio())
                    .phoneNumber(request.phoneNumber())
                    .address(buildAddress(request, country, city))
                    .build();

            user.setProfile(profile);

        } else {

            profile.setFirstname(request.firstname());
            profile.setLastname(request.lastname());
            profile.setAvatarUrl(request.avatarUrl());
            profile.setBio(request.bio());
            profile.setPhoneNumber(request.phoneNumber());

            profile.getAddress().setStreet(request.street());
            profile.getAddress().setPostalCode(request.postalCode());
            profile.getAddress().setCountry(country);
            profile.getAddress().setCity(city);

        }

        return profileMapper.toDto(profileRepository.save(profile));

    }


    private AddressEntity buildAddress(CreateProfileRequest request, CountryEntity country, CityEntity city) {
        return AddressEntity.builder()
                .street(request.street())
                .postalCode(request.postalCode())
                .country(country)
                .city(city)
                .build();
    }

    private String getCurrentUserEmail() {
        return SecurityContextHolder.getContext().getAuthentication().getName();
    }

}

