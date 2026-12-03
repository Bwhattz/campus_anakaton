package com.gabriel.campus_anakaton.model;

import com.gabriel.campus_anakaton.enums.RegistrationStatus;
import jakarta.persistence.*;
import lombok.*;

import java.security.SecureRandom;
import java.time.LocalDateTime;

@Entity
@Table(name = "registrations")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Registration {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "registration_id")
    private Long id;

    @Column(name = "registration_code", nullable = false, unique = true, updatable = false)
    private String registrationCode;

    @Column(name = "registration_date", nullable = false)
    private LocalDateTime registrationDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private RegistrationStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "registration_event_id", nullable = false)
    private Event event;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "registration_user_id", nullable = false)
    private User user;

    @PrePersist
    protected void prePersist() {

        this.generateRegistrationCode();

        if(registrationDate == null) {
            this.registrationDate = LocalDateTime.now();
        }

        if(status == null) {
            this.status = RegistrationStatus.CONFIRMED;
        }
    }

    private void generateRegistrationCode() {

        StringBuilder stringCode = new StringBuilder(8);
        SecureRandom random = new SecureRandom();

        for(int i = 0; i < registrationCode.length(); i++) {
            stringCode.append(random.nextInt());
        }

        this.registrationCode = stringCode.toString();
    }
}
