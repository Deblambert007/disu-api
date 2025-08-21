package me.deblambert.disu.features.auth.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import me.deblambert.disu.features.auth.domain.dto.request.CreateUserRequest;
import me.deblambert.disu.features.auth.service.AuthService;
import me.deblambert.disu.features.user.domain.dto.response.UserResponse;
import org.apache.coyote.BadRequestException;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.Arguments;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @MutationMapping
    public UserResponse createUser(@Argument("createUser") @Valid CreateUserRequest request) throws BadRequestException {
        return authService.createUser(request);
    }


}
