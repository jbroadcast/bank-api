package org.javadev.bankapi.exception;

public class PhoneOwnershipException extends ResourceOwnershipException {

    public PhoneOwnershipException(Long baseId, Long userId) {
        super("Phone", baseId, userId);
    }

}