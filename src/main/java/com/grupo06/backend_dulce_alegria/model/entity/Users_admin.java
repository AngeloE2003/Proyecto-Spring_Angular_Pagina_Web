package com.grupo06.backend_dulce_alegria.model.entity;

import java.util.Set;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "users_admin")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Users_admin {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(unique = true, nullable = false)
    private String correo;

    @Column(unique = true,nullable = false)
    private String contrasena;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name ="user_roles", joinColumns = @JoinColumn(name = "user_id"))
    @Column(name ="role")
    private Set<String> roles;
}
