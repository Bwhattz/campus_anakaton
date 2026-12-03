package com.gabriel.campus_anakaton.config.security;

import com.gabriel.campus_anakaton.enums.StatusProfile;
import com.gabriel.campus_anakaton.model.Role;
import com.gabriel.campus_anakaton.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RoleInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;

    @Override
    public void run(String... args) {

        createRole("ADMIN");
        createRole("ORGANIZE");
        createRole("PARTICIPANT");

    }

    public void createRole(String role) {

        StatusProfile statusProfile = StatusProfile.authorize(role);

        if(roleRepository.findByRole(role).isEmpty()) {
            roleRepository.save(Role.builder()
                    .status(statusProfile)
                    .build());
        }
    }
}