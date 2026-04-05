package com.sreekanth.financebackend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users") // IMPORTANT
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String email;

    @Enumerated(EnumType.STRING)
    private Role role;

    private boolean active;
}