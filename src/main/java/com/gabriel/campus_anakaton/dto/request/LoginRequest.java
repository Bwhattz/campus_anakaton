package com.gabriel.campus_anakaton.dto.request;

import com.gabriel.campus_anakaton.model.User;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record LoginRequest(

        @NotBlank(message = "Email precisa ser obrigátorio")
        @Email
        String email,

        @NotBlank(message = "Senha precisa ser obrigátorio")
        String password
) {
    public User loginEntity() {

        return User.builder()
                .email(this.email())
                .password(this.password())
                .build();
    }
}
