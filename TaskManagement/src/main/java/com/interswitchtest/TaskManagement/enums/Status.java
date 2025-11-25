package com.interswitchtest.TaskManagement.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum Status {
    PENDING ("PENDING"),
    IN_PROGRESS("iN PROGRESS"),
    COMPLETED("COMPLETED");



    private final String value;

    Status(String value) {
        this.value = value;
    }

    @JsonValue
    @Override
    public String toString() {
        return value;
    }

    @JsonCreator
    public static Status fromValue(String value) {
        for (Status type : Status.values()) {
            if (type.value.equalsIgnoreCase(value)) {
                return type;
            }
        }
        throw new IllegalArgumentException("Unknown Status: " + value);
    }
}

