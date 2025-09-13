package me.deblambert.disu.features.auth.events.dto;

public record AuthCreatedEvent(
        Long userId,
        String email,
        String username,
        int OTP
) {
}
