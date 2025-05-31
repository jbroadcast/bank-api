package org.javadev.bankapi.exception;

public class EmailOwnershipException extends EmailException {

    public EmailOwnershipException(String message) {
        super(message);
    }

    public EmailOwnershipException(Long emailId, Long userId) {
        super(String.format("Email with id: %d does not belong to user with id: %d", emailId, userId));
    }

}
