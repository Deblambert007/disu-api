package me.deblambert.disu.features.auth.domain.dto.request;

public record ConnectUserRequest(
        String email,
        String password
) {
}
