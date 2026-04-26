package com.datingapp.auth.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "users_auth")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    // getters and setters
    public Long getId() { return id; }

    public String getEmail() { return email; }

    public String getPassword() { return password; }

    public void setId(Long id) { this.id = id; }

    public void setEmail(String email) { this.email = email; }

    public void setPassword(String password) { this.password = password; }
}