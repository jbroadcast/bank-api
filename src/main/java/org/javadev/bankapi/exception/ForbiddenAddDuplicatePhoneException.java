package org.javadev.bankapi.exception;

public class ForbiddenAddDuplicatePhoneException extends ForbiddenOperationException {

    public ForbiddenAddDuplicatePhoneException(String phone) {
        super("add duplicate phone", phone);
    }

}