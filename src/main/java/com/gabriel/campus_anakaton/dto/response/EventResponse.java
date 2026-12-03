package com.gabriel.campus_anakaton.dto.response;

import com.gabriel.campus_anakaton.model.Event;

import java.time.LocalDateTime;

public record EventResponse(
        String title,
        String description,
        LocalDateTime eventDate,
        LocalDateTime startTime,
        LocalDateTime endTime,
        Integer capacity,
        String status
) {
    public static EventResponse fromEvent(Event event) {

        return new EventResponse(
                event.getTitle(),
                event.getDescription(),
                event.getEventDate(),
                event.getStartTime(),
                event.getEndTime(),
                event.getCapacity(),
                event.getStatus().name()

        );
    }
}
