package org.javadev.bankapi.exception;

public class EmailNotFoundException extends ResourceNotFoundException {

    public EmailNotFoundException(String message) {
        super(message);
    }

    public EmailNotFoundException(Long emailId) {
        super("Email", emailId);
    }

}