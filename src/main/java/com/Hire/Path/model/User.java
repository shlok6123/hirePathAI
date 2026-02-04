package com.Hire.Path.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;


import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String email;

    private String username;

    @NotNull
    private String password;

    @Enumerated(EnumType.STRING) // CRITICAL: Saves as "ADMIN", not "1"
    @Column(nullable = false)
    private Role role;

    @CreationTimestamp // CRITICAL: Auto-fills the date on save
    @Column(updatable = false) // Creation date should never change
    private LocalDateTime createdAt;
}
