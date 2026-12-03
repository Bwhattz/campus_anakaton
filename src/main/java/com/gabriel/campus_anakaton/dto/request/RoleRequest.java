package com.gabriel.workshop_api.dto.request;

import com.gabriel.workshop_api.enums.StatusProfile;
import com.gabriel.workshop_api.model.Role;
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
