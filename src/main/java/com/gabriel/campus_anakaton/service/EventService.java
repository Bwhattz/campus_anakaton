package com.gabriel.campus_anakaton.service;

import com.gabriel.campus_anakaton.error.EventNotFoundException;
import com.gabriel.campus_anakaton.model.Event;
import com.gabriel.campus_anakaton.model.User;
import com.gabriel.campus_anakaton.repository.EventRepository;
import com.gabriel.campus_anakaton.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class EventService {

    private final EventRepository eventRepository;

    private final UserRepository userRepository;

    private static final Long EXPIRATED_EVENT = Duration.ofHours(6).toMillis();

    public EventService(EventRepository eventRepository, UserRepository userRepository) {
        this.eventRepository = eventRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public Event save(Event event) {

        if(event == null) {
            throw new IllegalArgumentException("É necessário preeencher para salvar");
        }

        String userEmail = Objects.requireNonNull(SecurityContextHolder.getContext().getAuthentication()).getName();

        User organizer = userRepository.findByUserEmail(userEmail)
                        .orElseThrow(() -> new IllegalArgumentException("Organizador não encontrado"));

        event.setOrganize(organizer);

        eventRepository.findByConflictEvent(event.getOrganize().getId(), event.getStartTime(), event.getEndTime())
                .ifPresent(conflictEvent -> {
                    throw new IllegalArgumentException("Conflito de agenda: Este organizador já possui um evento marcado neste mesmo horário.");
                });

        validateTimeEvent(event);

        return eventRepository.save(event);
    }

    public void validateTimeEvent(Event event) {

        if(event.getStartTime().isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Data e o horário não pode ser no passado");
        }

        if(!event.getEndTime().isAfter(event.getStartTime())) {
            throw new IllegalArgumentException("O horário de terminio deve ser posterior ao horário de início");
        }

        if(Duration.between(event.getStartTime(), event.getEndTime()).toMillis() > EXPIRATED_EVENT) {
            throw new IllegalArgumentException("O evento não pode durar mais que 6 horas");
        }
    }

    @Transactional
    public List<Event> findAll() {
        return eventRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Event> findByCategoryId(Long categoryId) {
        return eventRepository.findByCategoryId(categoryId);
    }

    @Transactional(readOnly = true)
    public long getConfirmedRegistrationsCount(Long eventId) {
        if (!eventRepository.existsById(eventId)) {
            throw new EventNotFoundException("Evento não encontrado para contagem de inscrições.");
        }
        return eventRepository.countConfirmedRegistration(eventId);
    }

    @Transactional
    public Event update(Event event) {

        Event updateEvent = eventRepository.findById(event.getId())
                .orElseThrow(() -> new EventNotFoundException("Este evento não encontrado no sistema."));

        eventRepository.findByConflictEvent(event.getOrganize().getId(), event.getStartTime(), event.getEndTime()).ifPresent(conflictEvent -> {
            if(!conflictEvent.getId().equals(updateEvent.getId())) {
                throw new IllegalArgumentException("O horário escolhido colide com outro evento existente.");
            }
        });

        return eventRepository.save(updateEvent);
    }

    @Transactional
    public void delete(Long id) {

        if(!eventRepository.existsById(id)) {
            throw new EventNotFoundException("Este evento já foi apagado.");
        }

        eventRepository.deleteById(id);
    }
}
