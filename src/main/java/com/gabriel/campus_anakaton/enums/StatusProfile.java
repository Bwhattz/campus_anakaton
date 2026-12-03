package com.gabriel.campus_anakaton.enums;

public enum StatusProfile {

    ADMIN("ROLE_ADMIN"),
    ORGANIZE("ROLE_ORGANIZE"),
    PARTICIPANT("ROLE_PARTICIPANT");

    private final String authorize;

    StatusProfile(String authorize) {
        this.authorize = authorize;
    }

    public String getAuthorize() {
        return this.authorize;
    }

    public static StatusProfile authorize(String authorize) {

        for(StatusProfile auth : values()) {
            if(auth.authorize.equalsIgnoreCase(authorize)) {
                return auth;
            }
        }

        return StatusProfile.valueOf(authorize);
    }
}
