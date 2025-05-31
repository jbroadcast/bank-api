package org.javadev.bankapi.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public abstract class BaseNotFoundException extends RuntimeException {

    protected BaseNotFoundException(String message) {
        super(message);
    }

    protected BaseNotFoundException(String entityName, Long baseId) {
        super(String.format("%s not found with id: %d", entityName, baseId));
    }

}