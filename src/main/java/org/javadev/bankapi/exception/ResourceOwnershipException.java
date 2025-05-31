package org.javadev.bankapi.exception;

public abstract class ResourceOwnershipException extends RuntimeException {

    protected ResourceOwnershipException(String entityName, Long baseId, Long userId) {
        super(String.format("%s with id: %d does not belong to user with id: %d", entityName, baseId, userId));
    }

}