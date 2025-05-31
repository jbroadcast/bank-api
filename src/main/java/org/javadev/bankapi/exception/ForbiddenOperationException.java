package org.javadev.bankapi.exception;

public abstract class ForbiddenOperationException extends RuntimeException {

    protected ForbiddenOperationException(String operation, Long userId) {
        super(String.format("Cannot perform operation '%s' for user with id: %d", operation, userId));
    }

    protected ForbiddenOperationException(String operation, String value) {
        super(String.format("Cannot perform operation '%s' for entity with value: %s", operation, value));
    }

}