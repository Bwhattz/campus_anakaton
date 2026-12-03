package com.gabriel.campus_anakaton.enums;

public enum EventStatus {

    ACTIVE("ACTIVE"),
    CONFIRMED("CONFIRM"),
    CANCELLED("CANCELLED");

    private String status;

    EventStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return this.status;
    }
}
