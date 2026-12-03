package com.gabriel.workshop_api.dto.response;

import com.gabriel.workshop_api.model.Certificate;
import com.gabriel.workshop_api.model.Event;
import com.gabriel.workshop_api.model.Registration;
import com.gabriel.workshop_api.model.User;

import java.util.Optional;

public record CertificateResponse(

        Long id,
        String codeCertificate,
        Long registrationId,
        String studentName,
        String eventTitle
) {
    public static CertificateResponse fromCertificate(Certificate certificate) {

        if(certificate == null) {
            return null;
        }

        Optional<Registration> registration = Optional.ofNullable(certificate.getRegistration());

        Long registrationId = registration
                .map(Registration::getId)
                .orElse(null);

        String name = registration
                .map(Registration::getUser)
                .map(User::getName)
                .orElse("Estudante não identificado");

        String title = registration
                .map(Registration::getEvent)
                .map(Event::getTitle)
                .orElse("O título do evento não informado");

        return new CertificateResponse(
                certificate.getId(),
                certificate.getCodeCertificate(),
                registrationId,
                name,
                title
        );
    }
}
