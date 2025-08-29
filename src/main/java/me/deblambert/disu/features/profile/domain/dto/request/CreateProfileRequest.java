package me.deblambert.disu.features.profile.domain.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Pattern;
import org.hibernate.validator.constraints.URL;

public record CreateProfileRequest(

        @NotNull(message = "First name is required")
        @Size(min = 2, message = "First name must be at least 2 characters long")
        String firstname,

        @NotNull(message = "Last name is required")
        @Size(min = 2, message = "Last name must be at least 2 characters long")
        String lastname,

        @URL(message = "Avatar URL must be a valid URL")
        String avatarUrl,

        String bio,

        @Pattern(
                regexp = "^\\+(?:[0-9] ?){6,14}[0-9]$",
                message = "Invalid phone number. Example: +33 6 12 34 56 78"
        )
        String phoneNumber,

        String street,

        String postalCode,

        @NotNull(message = "Country is required")
        Long countryId,

        @NotNull(message = "City is required")
        Long cityId

) {}
