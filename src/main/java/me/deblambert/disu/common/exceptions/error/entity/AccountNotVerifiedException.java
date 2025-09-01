package me.deblambert.disu.common.exceptions.error.entity;

import org.springframework.security.authentication.DisabledException;

public class AccountNotVerifiedException extends DisabledException {
    public AccountNotVerifiedException(String message) {
        super(message);
    }
}
