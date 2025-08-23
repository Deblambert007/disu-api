package me.deblambert.disu.features.auth.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import me.deblambert.disu.features.auth.domain.dto.request.ConnectUserRequest;
import me.deblambert.disu.features.auth.domain.dto.request.CreateUserRequest;
import me.deblambert.disu.features.auth.domain.dto.request.VerifyUserOtpRequest;
import me.deblambert.disu.features.auth.domain.dto.response.ConnectUserResponse;
import me.deblambert.disu.features.auth.service.AuthService;
import me.deblambert.disu.features.user.domain.dto.response.UserResponse;
import org.apache.coyote.BadRequestException;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.Arguments;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @MutationMapping
    public UserResponse createUser(@Argument("createUser") @Valid CreateUserRequest request) throws BadRequestException {
        return this.authService.createUser(request);
    }

    @MutationMapping
    public UserResponse verifyOtpUser(@Argument("verifyOtp") @Valid VerifyUserOtpRequest request) throws BadRequestException {
        return this.authService.verifyOtp(request);
    }

    @QueryMapping
    public ConnectUserResponse connectUser(@Argument("connect") @Valid ConnectUserRequest request) throws BadRequestException {
        return this.authService.connectUser(request);
    }

}
