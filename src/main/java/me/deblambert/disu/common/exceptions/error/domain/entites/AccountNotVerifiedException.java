package me.deblambert.disu.common.exceptions.error.domain.entites;

public class AccountNotVerifiedException extends RuntimeException {
    public AccountNotVerifiedException(String message) {
        super(message);
    }
}
