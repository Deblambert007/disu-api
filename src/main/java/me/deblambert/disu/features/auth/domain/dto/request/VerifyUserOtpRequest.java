package me.deblambert.disu.features.auth.domain.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record VerifyUserOtpRequest(
        @Email(message = "Invalid format Email!")
        @NotBlank(message = "Email is required!")
        String email,

        @NotNull(message = "otp is required!")
        Integer otp
) {
}
