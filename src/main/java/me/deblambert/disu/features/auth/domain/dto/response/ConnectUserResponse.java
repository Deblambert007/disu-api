package me.deblambert.disu.features.auth.domain.dto.response;

import me.deblambert.disu.features.user.domain.dto.response.UserResponse;

public record ConnectUserResponse(
        String token
) {
}
