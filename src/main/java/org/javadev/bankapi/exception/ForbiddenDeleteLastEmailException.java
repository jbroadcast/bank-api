package org.javadev.bankapi.exception;

public class ForbiddenDeleteLastEmailException extends ForbiddenOperationException {

    public ForbiddenDeleteLastEmailException(Long userId) {
        super("delete last email", userId);
    }

}