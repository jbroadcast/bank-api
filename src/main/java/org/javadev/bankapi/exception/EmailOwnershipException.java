package org.javadev.bankapi.exception;

public class EmailOwnershipException extends ResourceOwnershipException {

    public EmailOwnershipException(Long baseId, Long userId) {
        super("Email", baseId, userId);
    }

}