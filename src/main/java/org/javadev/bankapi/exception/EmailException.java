package org.javadev.bankapi.exception;

public abstract class EmailException extends RuntimeException {

    protected EmailException(String message) {
        super(message);
    }

}