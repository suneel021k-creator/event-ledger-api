package com.example.ledger.entity;

public enum EventType {

    CREDIT,
    DEBIT;

    public static EventType from(String value) {

        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(
                    "Event type cannot be null or empty");
        }

        try {
            return EventType.valueOf(value.trim().toUpperCase());
        } catch (Exception e) {
            throw new IllegalArgumentException(
                    "Unknown event type. Allowed values: CREDIT, DEBIT");
        }
    }
}