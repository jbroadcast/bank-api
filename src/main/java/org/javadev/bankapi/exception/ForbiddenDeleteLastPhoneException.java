package org.javadev.bankapi.exception;

public class ForbiddenDeleteLastPhoneException extends ForbiddenOperationException {

    public ForbiddenDeleteLastPhoneException(Long userId) {
        super("delete last phone", userId);
    }

}