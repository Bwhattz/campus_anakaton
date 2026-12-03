package com.gabriel.campus_anakaton.dto.request;

import com.gabriel.campus_anakaton.enums.StatusProfile;
import com.gabriel.campus_anakaton.model.Role;
import jakarta.validation.constraints.NotBlank;

public record RoleRequest(

        @NotBlank(message = "O tipo de perfil é obrigátorio")
        String status
) {
    public Role toEntity() {

        StatusProfile profile = StatusProfile.authorize(this.status());

        return Role.builder()
                .status(profile)
                .build();
    }
}
