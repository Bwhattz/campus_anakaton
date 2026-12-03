package com.gabriel.campus_anakaton.enums;

public enum UserStatus {

    ACTIVED("ACTIVE"),
    DESACTIVED("DESACTIVE"),
    INACTIVED("INACTIVE");

    private String status;

    UserStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return this.status;
    }
}
