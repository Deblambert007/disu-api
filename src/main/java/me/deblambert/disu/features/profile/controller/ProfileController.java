package me.deblambert.disu.features.profile.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import me.deblambert.disu.features.profile.domain.dto.request.CreateProfileRequest;
import me.deblambert.disu.features.profile.domain.dto.response.ProfileResponse;
import me.deblambert.disu.features.profile.service.ProfileService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
@PreAuthorize("isAuthenticated()")
public class ProfileController {

    private final ProfileService profileService;

    @MutationMapping
    public ProfileResponse upsertProfile(@Argument("createProfile") @Valid CreateProfileRequest request) {
        return this.profileService.upsertProfile(request);
    }

}
