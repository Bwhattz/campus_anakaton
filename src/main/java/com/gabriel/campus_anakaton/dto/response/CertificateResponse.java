package com.gabriel.campus_anakaton.dto.response;

import com.gabriel.campus_anakaton.model.Certificate;
import com.gabriel.campus_anakaton.model.Event;
import com.gabriel.campus_anakaton.model.Registration;
import com.gabriel.campus_anakaton.model.User;

import java.time.LocalDate;
import java.util.Optional;

public record CertificateResponse(
        String codeCertificate,
        Long registrationId,
        String studentName,
        String eventTitle
) {
    public static CertificateResponse fromCertificate(Certificate certificate) {

        Registration registration = certificate.getRegistration();

        Long registrationId = registration != null ? registration.getId() : null;

        String studentName = (registration != null && registration.getUser() != null) ? registration.getUser().getName()
                : "Estudante não identificado";

        String eventTitle = (registration != null && registration.getEvent() != null) ? registration.getEvent().getTitle()
                : "Título do evento não identificado";

        return new CertificateResponse(
                certificate.getCodeCertificate(),
                registrationId,
                studentName,
                eventTitle
        );
    }
}
