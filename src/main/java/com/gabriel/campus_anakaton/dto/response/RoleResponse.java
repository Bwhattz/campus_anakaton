package com.gabriel.campus_anakaton.dto.response;

import com.gabriel.campus_anakaton.model.Role;

public record RoleResponse(

        String status

) {
    public static RoleResponse fromRole(Role role) {

        return new RoleResponse(
                role.getStatus().name()
        );
    }
}
