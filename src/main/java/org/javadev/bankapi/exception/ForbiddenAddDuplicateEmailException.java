package org.javadev.bankapi.exception;

public class ForbiddenAddDuplicateEmailException extends ForbiddenOperationException {

    public ForbiddenAddDuplicateEmailException(String email) {
        super("add duplicate email", email);
    }

}