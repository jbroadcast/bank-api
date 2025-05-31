package org.javadev.bankapi.exception;

public class PhoneNotFoundException extends ResourceNotFoundException {

    public PhoneNotFoundException(String message) {
        super(message);
    }

    public PhoneNotFoundException(Long phoneId) {
        super("Phone", phoneId);
    }

}