package com.gabriel.workshop_api.service;

import com.gabriel.workshop_api.enums.RegistrationStatus;
import com.gabriel.workshop_api.error.RegistrationNotFoundException;
import com.gabriel.workshop_api.model.Event;
import com.gabriel.workshop_api.model.Registration;
import com.gabriel.workshop_api.model.User;
import com.gabriel.workshop_api.repository.EventRepository;
import com.gabriel.workshop_api.repository.RegistrationRepository;
import com.gabriel.workshop_api.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class RegistrationService {

    private final RegistrationRepository registrationRepository;

    private final UserRepository userRepository;

    private final EventRepository eventRepository;

    public RegistrationService(RegistrationRepository registrationRepository, UserRepository userRepository, EventRepository eventRepository) {
        this.registrationRepository = registrationRepository;
        this.userRepository = userRepository;
        this.eventRepository = eventRepository;

    }

    @Transactional
    public Registration save(Registration registration) {

        User userId = userRepository.findById(registration.getUser().getId())
                        .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado"));

        Event eventId = eventRepository.findById(registration.getEvent().getId())
                        .orElseThrow(() -> new IllegalArgumentException("Evento não encontrado"));

        registration.setUser(userId);
        registration.setEvent(eventId);

        conflictRegistration(registration);

        return registrationRepository.save(registration);
    }

    @Transactional(readOnly = true)
    public List<Registration> findAll() {
        return registrationRepository.findAll();
    }

    public void conflictRegistration(Registration registration) {
        if(registrationRepository != null && registrationRepository.existsById(registration.getId())) {
            throw new IllegalArgumentException("O registro escolhido colide com o registro existente");
        }
    }

    @Transactional(readOnly = true)
    public List<Registration> findByFutureRegistration() {
        return registrationRepository.findByFutureRegistration();
    }

    @Transactional(readOnly = true)
    public Optional<Registration> findByEvent(Long eventId) {
        return registrationRepository.findByEvent(eventId);
    }

    @Transactional
    public Registration update(Registration registration) {

        Registration foundRegistration = registrationRepository.findById(registration.getId())
                .orElseThrow(() -> new RegistrationNotFoundException("Este registro não existe."));

        registrationRepository.findByUserAndEvent(registration.getUser().getId(), registration.getEvent().getId()).ifPresent(existsRegis -> {
            if(!existsRegis.getId().equals(foundRegistration.getId())) {
                throw new IllegalArgumentException("Este registro já existe pois colide com outro registro.");
            }
        });
        return registrationRepository.save(foundRegistration);
    }

    @Transactional
    public void deleteId(Long id) {

        if(id == null || !registrationRepository.existsById(id)) {
            throw new IllegalArgumentException("Não foi necessário excluir a matricula");
        }

        Registration registration = registrationRepository.findById(id)
                        .orElseThrow(() -> new IllegalArgumentException("Matricula não encontrada"));

        registration.setStatus(RegistrationStatus.CANCELLED);

        registrationRepository.deleteById(id);
    }
}
