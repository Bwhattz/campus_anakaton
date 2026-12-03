package com.gabriel.campus_anakaton.dto.request;

import com.gabriel.campus_anakaton.model.Certificate;
import com.gabriel.campus_anakaton.model.Registration;
import jakarta.validation.constraints.NotNull;

public record CertificateRequest(

        @NotNull(message = "O registro do certificado precisa ser obrigátorio")
        Long idRegistrationCertificate
) {
    public Certificate toEntity() {

        return Certificate.builder()
                .registration(Registration.builder()
                        .id(this.idRegistrationCertificate())
                        .build())
                .build();
    }
}
