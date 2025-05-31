package org.javadev.bankapi.exception;

public class ForbiddenDeleteLastEmailException extends ForbiddenOperationException {

    public ForbiddenDeleteLastEmailException(String message) {
        super(message);
    }

    public ForbiddenDeleteLastEmailException(Long userId) {
        super(userId, "delete last email");
    }

}