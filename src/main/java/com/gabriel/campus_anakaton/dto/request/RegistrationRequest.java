package com.gabriel.campus_anakaton.dto.request;

import com.gabriel.campus_anakaton.enums.RegistrationStatus;
import com.gabriel.campus_anakaton.model.Event;
import com.gabriel.campus_anakaton.model.Registration;
import com.gabriel.campus_anakaton.model.User;
import jakarta.validation.constraints.NotNull;

public record RegistrationRequest(


        @NotNull(message = "O ID do usuário participante é obrigatório.")
        Long userId,

        @NotNull(message = "O ID do evento acadêmico é obrigatório.")
        Long eventId,

        RegistrationStatus registrationStatus
) {

    public Registration toEntity() {

        return Registration.builder()
                .user(User.builder().id(this.userId).build())
                .event(Event.builder().id(this.eventId).build())
                .status(this.registrationStatus != null ? this.registrationStatus : RegistrationStatus.CONFIRMED)
                .build();
    }
}
