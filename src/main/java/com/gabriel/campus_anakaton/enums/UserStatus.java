package com.gabriel.workshop_api.enums;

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
