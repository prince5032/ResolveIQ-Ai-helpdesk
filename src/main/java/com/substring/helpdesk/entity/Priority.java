package com.substring.helpdesk.entity;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum Priority {
    LOW, MEDIUM, HIGH,URGENT;

    @JsonCreator
    public static Priority fromString(String value) {
        if (value == null || value.trim().isEmpty()) return null;
        return Priority.valueOf(value.trim().toUpperCase());
    }


}
