package com.jsp.Thymeleaf_demo;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    // getters and setters
    public Long getId() { return id; }
    public String getEmail() { return email; }

    public void setId(Long id) { this.id = id; }
    public void setEmail(String email) { this.email = email; }
}