package com.shrinetours.api.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    private String id;

    private String name;
    private String email;
    private String password;
    private String phone;
    private LocalDate dob;
    private String avatarUrl;
    private String level;
    private Double levelProgress;
    private Integer tripsCompleted;
    private Boolean premium;

    @PrePersist
    public void prePersist() {
        if (id == null || id.isBlank()) {
            id = UUID.randomUUID().toString();
        }
        if (premium == null) {
            premium = false;
        }
    }
}