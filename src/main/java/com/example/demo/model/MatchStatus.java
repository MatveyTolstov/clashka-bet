package com.example.demo.model;

public enum MatchStatus {
    PENDING(0),    // Ожидает начала
    LIVE(1),       // Идет
    FINISHED(2),   // Завершен
    CANCELLED(3);  // Отменен

    private final int value;

    MatchStatus(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public static MatchStatus fromValue(int value) {
        for (MatchStatus status : MatchStatus.values()) {
            if (status.value == value) {
                return status;
            }
        }
        throw new IllegalArgumentException("Unknown status value: " + value);
    }
}


