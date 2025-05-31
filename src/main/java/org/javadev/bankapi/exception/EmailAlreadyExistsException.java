package org.javadev.bankapi.exception;

public class EmailAlreadyExistsException extends EmailException {

    public EmailAlreadyExistsException(String email) {
        super(String.format("Email is already in use: %s", email));
    }

}