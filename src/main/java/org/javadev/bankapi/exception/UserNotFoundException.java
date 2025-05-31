package org.javadev.bankapi.exception;

public class UserNotFoundException extends BaseNotFoundException {

    public UserNotFoundException(String message) {
        super(message);
    }

    public UserNotFoundException(Long userId) {
        super("User", userId);
    }

}