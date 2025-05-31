package org.javadev.bankapi.constant;

public final class Regexp {

    public static final String EMAIL_REGEXP = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";

    public static final String PHONE_REGEXP = "^7\\d{10}$";

    private Regexp() {
    }

}
