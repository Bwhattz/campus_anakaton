package com.gabriel.campus_anakaton.dto.request;

import com.gabriel.campus_anakaton.enums.UserStatus;
import com.gabriel.campus_anakaton.model.User;
import jakarta.validation.constraints.*;

public record UserRequest(

        @NotBlank(message = "O nome precisa ser obrigátorio")
        @Size(max = 150, message = "O limite é apenas 150 caracteres")
        String name,

        @NotBlank(message = "Email precisa ser obrigátorio")
        @Email
        String email,

        @NotBlank(message = "A senha precisa ser obrigátoria")
        @Size(min = 6, message = "É necessário pelo menos 6 caracteres")
        @Pattern(regexp =
                "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{6,}$")
        String password
) {
    public User toEntityUser() {

        return User.builder()
                .name(this.name())
                .email(this.email())
                .password(this.password())
                .status(UserStatus.ACTIVED)
                .build();
    }
}
