package me.deblambert.disu.common.exceptions.validator.domain.dto;

import java.time.LocalDateTime;
import java.util.Map;

public record ValidatorResponse(
        LocalDateTime timestamp,
        int status,
        String error,
        String path,
        Map<String, String> errors
) {
    public ValidatorResponse(int status, String error, String path, Map<String, String> errors) {
        this(LocalDateTime.now(), status, error, path, errors);
    }
}
