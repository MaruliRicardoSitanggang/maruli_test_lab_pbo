package com.CareVibe.model;

import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotBlank;

@Entity
public class User extends Account {

    @NotBlank(message = "Nama lengkap wajib diisi")
    private String fullName;

    public User() {
        // Polymorphism: Mengubah nilai default (role) saat objek User dibuat
        super.setRole("ROLE_USER");
    }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
}