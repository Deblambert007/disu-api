package me.deblambert.disu.features.user.controller;

import lombok.RequiredArgsConstructor;
import me.deblambert.disu.features.user.domain.dto.response.UserResponse;
import me.deblambert.disu.features.user.service.UserService;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;


@Controller
@RequiredArgsConstructor
public class UserController {
    

    private final UserService userService;

    @QueryMapping
    @PreAuthorize("isAuthenticated()")
    public UserResponse currentUser() {
        return this.userService.getCurrentUser();
    }



}
