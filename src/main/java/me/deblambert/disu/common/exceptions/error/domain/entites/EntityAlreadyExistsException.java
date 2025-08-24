package me.deblambert.disu.common.exceptions.error.domain.entites;

public class EntityAlreadyExistsException extends RuntimeException {
    public EntityAlreadyExistsException(String message) {
        super(message);
    }
}
