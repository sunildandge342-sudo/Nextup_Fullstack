package com.team.waitless_backend.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "users")
@Getter
@Setter
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String email;

    @JsonIgnore   // 🔐 HIDE PASSWORD FROM API RESPONSE
    private String password;

    @Column(nullable = false)
    private String role = "USER"; // "ADMIN" or "USER"

    private String phone;
}


