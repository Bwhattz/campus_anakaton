package com.gabriel.campus_anakaton.dto.response;

import com.gabriel.campus_anakaton.model.User;

import java.util.Collections;
import java.util.List;

public record UserResponse(
        String codeUser,
        String name,
        List<String> roles
) {
    public static UserResponse fromUser(User user) {

        final List<String> roles = user.getRoles() != null ? user.getRoles().stream()
                .map(role -> role.getStatus().name())
                .toList()
                : Collections.emptyList();

        return new UserResponse(
                user.getCodeUser(),
                user.getName(),
                roles
        );
    }
}
