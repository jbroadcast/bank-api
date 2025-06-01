package org.javadev.bankapi.specification.filter;

import lombok.Getter;

@Getter
public enum UserField {
    NAME("name"),
    PHONE("phone"),
    EMAIL("email"),
    DATE_OF_BIRTH("dateOfBirth");

    private final String fieldName;

    UserField(String fieldName) {
        this.fieldName = fieldName;
    }

}
