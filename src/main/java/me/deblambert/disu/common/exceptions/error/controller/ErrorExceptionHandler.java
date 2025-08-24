package me.deblambert.disu.common.exceptions.error.controller;

import graphql.GraphQLError;
import me.deblambert.disu.common.exceptions.error.domain.entites.AccountNotVerifiedException;
import me.deblambert.disu.common.exceptions.error.domain.entites.EntityAlreadyExistsException;
import org.apache.coyote.BadRequestException;
import org.springframework.graphql.data.method.annotation.GraphQlExceptionHandler;
import org.springframework.graphql.execution.ErrorType;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.ControllerAdvice;

import java.time.Instant;
import java.util.Map;

@ControllerAdvice
public class ErrorExceptionHandler {

    @GraphQlExceptionHandler(EntityAlreadyExistsException.class)
    public GraphQLError handleEntityAlreadyExistsException(EntityAlreadyExistsException exception) {
        return GraphQLError.newError()
                .message(exception.getMessage())
                .errorType(ErrorType.BAD_REQUEST)
                .extensions(Map.of(
                        "code", "USER_001",
                        "entity", "UserEntity",
                        "field", "email",
                        "timestamp", Instant.now()
                ))
                .build();
    }

    @GraphQlExceptionHandler(UsernameNotFoundException.class)
    public GraphQLError handleUsernameNotFoundException(UsernameNotFoundException exception) {
        return GraphQLError.newError()
                .message(exception.getMessage())
                .errorType(ErrorType.NOT_FOUND)
                .extensions(Map.of(
                        "code", "USER_002",
                        "entity", "UserEntity",
                        "field", "username",
                        "timestamp", Instant.now()
                ))
                .build();
    }

    @GraphQlExceptionHandler(AccountNotVerifiedException.class)
    public GraphQLError handleAccountNotVerifiedException(AccountNotVerifiedException exception) {
        return GraphQLError.newError()
                .message(exception.getMessage())
                .errorType(ErrorType.FORBIDDEN)
                .extensions(Map.of(
                        "code", "USER_003",
                        "entity", "UserEntity",
                        "field", "isVerified",
                        "timestamp", Instant.now()
                ))
                .build();
    }

    @GraphQlExceptionHandler(BadRequestException.class)
    public GraphQLError handleVerifyOTPException(BadRequestException exception) {
        return GraphQLError.newError()
                .message(exception.getMessage())
                .errorType(ErrorType.BAD_REQUEST)
                .extensions(Map.of(
                        "code", "USER_004",
                        "entity", "UserEntity",
                        "field", "OTP",
                        "timestamp", Instant.now()
                ))
                .build();
    }


}
