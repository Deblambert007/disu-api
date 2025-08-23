package me.deblambert.disu.features.auth.domain.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record ConnectUserRequest(
        @NotBlank
        @Email
        String email,

        @NotBlank
        String password
) {
}
