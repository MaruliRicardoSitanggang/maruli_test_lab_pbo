package com.CareVibe.model;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;

@MappedSuperclass // Menandakan class ini adalah induk, tapi tidak dibuatkan tabel khusus untuknya
public abstract class BaseEntity { // Penerapan Pilar Abstraction

    // Penerapan Pilar Encapsulation (variabel private, diakses lewat getter/setter)
    @Id // Menandakan ini adalah Primary Key di database
    @GeneratedValue(strategy = GenerationType.IDENTITY) // ID akan bertambah otomatis (Auto Increment: 1, 2, 3, dst)
    private Long id;

    // Getter
    public Long getId() {
        return id;
    }

    // Setter
    public void setId(Long id) {
        this.id = id;
    }
}