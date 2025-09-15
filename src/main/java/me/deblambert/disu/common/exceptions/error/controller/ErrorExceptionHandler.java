package me.deblambert.disu.common.exceptions.error.controller;

import graphql.GraphQLError;
import graphql.GraphqlErrorBuilder;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.ConstraintViolationException;
import me.deblambert.disu.common.exceptions.error.entity.AccountNotVerifiedException;
import me.deblambert.disu.common.exceptions.error.entity.EntityAlreadyExistsException;
import org.apache.coyote.BadRequestException;
import org.springframework.graphql.data.method.annotation.GraphQlExceptionHandler;
import org.springframework.graphql.execution.ErrorType;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.ControllerAdvice;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@ControllerAdvice
public class ErrorExceptionHandler {

    @GraphQlExceptionHandler(EntityNotFoundException.class)
    public GraphQLError handleEntityNotFoundException(EntityNotFoundException exception) {
        return GraphQLError.newError()
                .message(exception.getMessage())
                .errorType(ErrorType.NOT_FOUND)
                .extensions(Map.of(
                        "code", "USER_001",
                        "entity", "UserEntity",
                        "timestamp", Instant.now()
                ))
                .build();
    }

    @GraphQlExceptionHandler(EntityAlreadyExistsException.class)
    public GraphQLError handleEntityAlreadyExistsException(EntityAlreadyExistsException exception) {
        return GraphQLError.newError()
                .message(exception.getMessage())
                .errorType(ErrorType.BAD_REQUEST)
                .extensions(Map.of(
                        "code", "USER_002",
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
                        "code", "USER_003",
                        "entity", "UserEntity",
                        "field", "username",
                        "timestamp", Instant.now()
                ))
                .build();
    }

    @GraphQlExceptionHandler(DisabledException.class)
    public GraphQLError handleAccountNotVerifiedException(DisabledException exception) {
        return GraphQLError.newError()
                .message(exception.getMessage())
                .errorType(ErrorType.FORBIDDEN)
                .extensions(Map.of(
                        "code", "USER_004",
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
                        "code", "USER_005",
                        "entity", "UserEntity",
                        "field", "OTP",
                        "timestamp", Instant.now()
                ))
                .build();
    }

    @GraphQlExceptionHandler(ConstraintViolationException.class)
    public GraphQLError handleConstraintViolationException(ConstraintViolationException ex) {

        List<Map<String, String>> violations = ex.getConstraintViolations()
                .stream()
                .map(violation -> Map.of(
                        "field", violation.getPropertyPath().toString(),
                        "message", violation.getMessage()
                ))
                .collect(Collectors.toList()).reversed();

        return GraphqlErrorBuilder.newError()
                .message("Validation failed for input.")
                .errorType(ErrorType.BAD_REQUEST)
                .extensions(Map.of(
                                "timestamp", Instant.now(),
                                "code", "VALIDATION_ERROR",
                                "violations", violations
                        )
                )
                .build();
    }

}
