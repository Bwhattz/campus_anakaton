package com.gabriel.campus_anakaton.dto.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.gabriel.campus_anakaton.enums.EventStatus;
import com.gabriel.campus_anakaton.model.Category;
import com.gabriel.campus_anakaton.model.Event;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDateTime;

public record EventRequest(

        @NotBlank(message = "O título do evento é obrigátorio")
        String title,

        @NotBlank(message = "A descrição do evento é obrigátorio")
        String description,

        @NotNull(message = "A data do evento precisa ser obrigatório")
        LocalDateTime eventDate,

        @NotNull(message = "O horário do início do evento é obrigátorio")
        LocalDateTime startTime,

        @NotNull(message = "O horário de terminio do evento é obrigátorio")
        LocalDateTime endTime,

        @NotNull(message = "A capacidade de evento é obrigátorio")
        @Positive(message = "A capacidade do evento precisa ser maior que zero")
        Integer capacity,

        EventStatus eventStatus,

        @NotNull(message = "A categoria do evento precisa ser obrigátorio")
        Long idCategory
) {

    public Event toEntity() {

        Category category = new Category();

        category.setId(this.idCategory());

        return Event.builder()
                .title(this.title())
                .description(this.description())
                .eventDate(this.eventDate())
                .startTime(this.startTime())
                .endTime(this.endTime())
                .capacity(this.capacity())
                .status(EventStatus.CONFIRMED)
                .category(category)
                .build();
    }
}
