package me.deblambert.disu.features.profile.service;

import lombok.RequiredArgsConstructor;
import me.deblambert.disu.features.profile.repository.ProfileRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProfileService {

    private final ProfileRepository profileRepository;

}
