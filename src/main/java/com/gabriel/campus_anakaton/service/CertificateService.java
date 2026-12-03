package com.gabriel.campus_anakaton.service;

import com.gabriel.campus_anakaton.error.RegistrationNotFoundException;
import com.gabriel.campus_anakaton.model.Certificate;
import com.gabriel.campus_anakaton.model.Registration;
import com.gabriel.campus_anakaton.repository.CertificateRepository;
import com.gabriel.campus_anakaton.repository.RegistrationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CertificateService {

    private RegistrationRepository registrationRepository;
    private CertificateRepository certificateRepository;

    @Transactional
    public Certificate save(Certificate certificate) {

        Registration registration = registrationRepository.findById(certificate.getRegistration().getId())
                .orElseThrow(() -> new IllegalArgumentException("Matricula não encontrada."));

        certificate.setRegistration(registration);

        return certificateRepository.save(certificate);
    }

    @Transactional(readOnly = true)
    public List<Certificate> findAll() {
        return certificateRepository.findAll();
    }


    @Transactional
    public Certificate generateCertificate(Long registrationId) {

        Registration registration = registrationRepository.findById(registrationId)
                .orElseThrow(() -> new RegistrationNotFoundException("Inscrição não encontrada."));

        if(!"CONFIRM".equalsIgnoreCase(registration.getStatus().name())) {
            throw new IllegalArgumentException("");
        }

        certificateRepository.findByRegistrationId(registrationId).ifPresent(certificate -> {
            throw new IllegalArgumentException("Certificado já emitido");
        });

        Certificate certificate = Certificate.builder()
                .registration(registration)
                .build();

        return certificateRepository.save(certificate);
    }

    @Transactional
    public Registration update(Registration registration) {

        if(registration == null || registration.getId() == null) {
            throw new IllegalArgumentException("");
        }

        Registration foundRegistration = registrationRepository.findById(registration.getId())
                .orElseThrow(() -> new IllegalArgumentException(""));

        foundRegistration.setRegistrationCode(registration.getRegistrationCode());

        return registrationRepository.save(foundRegistration);
    }

    @Transactional
    public void delete(Long id) {

        if(!certificateRepository.existsById(id)) {
            throw new IllegalArgumentException("Este certificado não pôde ser encontrado para exclusão.");
        }

        certificateRepository.deleteById(id);
    }


    @Transactional(readOnly = true)
    public Optional<Certificate> findByCode(String code) {
        return certificateRepository.findByCodeCertificate(code);
    }
}
