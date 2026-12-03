package com.gabriel.campus_anakaton.error;

public class RegistrationNotFoundException extends RuntimeException{

    public RegistrationNotFoundException(String message) {
        super(message);
    }
}
