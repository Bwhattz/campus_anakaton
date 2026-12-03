package com.gabriel.workshop_api.model;

import com.gabriel.workshop_api.enums.StatusProfile;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "roles")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "role_name", nullable = false, unique = true)
    private StatusProfile status;

    @ManyToMany(mappedBy = "roles")
    private Set<User> users = new HashSet<>();

    public void update(Role updateRole) {

        if(updateRole.getStatus() != null) {
            this.status = updateRole.getStatus();
        }
    }
}
