package org.javadev.bankapi.exception;

public abstract class ForbiddenOperationException extends RuntimeException {

    protected ForbiddenOperationException(String message) {
        super(message);
    }

    protected ForbiddenOperationException(Long userId, String operation) {
        super(String.format("Cannot perform operation '%s' for user with id: %d", operation, userId));
    }

}
