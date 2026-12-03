package com.gabriel.campus_anakaton.dto.response;

import com.gabriel.campus_anakaton.enums.RegistrationStatus;
import com.gabriel.campus_anakaton.model.Event;
import com.gabriel.campus_anakaton.model.Registration;
import com.gabriel.campus_anakaton.model.User;

import java.time.LocalDateTime;
import java.util.Optional;

public record RegistrationResponse(
        LocalDateTime registrationDate,
        RegistrationStatus status,
        Long eventId,
        Long userId
) {
        public static RegistrationResponse fromRegistration(Registration registration) {

                Long eventId = registration.getEvent() != null ? registration.getEvent().getId() : null;

                Long userId = registration.getUser() != null ? registration.getUser().getId() : null;

                return new RegistrationResponse(
                        registration.getRegistrationDate(),
                        registration.getStatus(),
                        eventId,
                        userId
                );
        }
}
