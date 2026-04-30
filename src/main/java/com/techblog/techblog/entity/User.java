package com.techblog.techblog.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    private String password;

    // ✅ Changed from String to Role Enum
    @Enumerated(EnumType.STRING)
    private Role role;

    // ================================
    // ✅ Constructors
    // ================================
    public User() {
    }

    // ✅ Updated constructor to accept Role enum
    public User(String name, String email, String password, Role role) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    // ================================
    // ✅ Getters and Setters
    // ================================
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    // ✅ Updated Getter to return Role enum
    public Role getRole() {
        return role;
    }

    // ✅ Updated Setter to accept Role enum
    public void setRole(Role role) {
        this.role = role;
    }
}
