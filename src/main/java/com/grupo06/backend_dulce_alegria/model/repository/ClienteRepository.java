package com.grupo06.backend_dulce_alegria.model.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.grupo06.backend_dulce_alegria.model.entity.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente,Integer>{
    // --- CLIENTES ---
    @Query(value = "SELECT COUNT(*) FROM clientes WHERE MONTH(fecha_registro) = MONTH(CURRENT_DATE()) AND YEAR(fecha_registro) = YEAR(CURRENT_DATE())", nativeQuery = true)
    Long countClientesMesActual();

    @Query(value = "SELECT COUNT(*) FROM clientes WHERE MONTH(fecha_registro) = MONTH(CURRENT_DATE() - INTERVAL 1 MONTH) AND YEAR(fecha_registro) = YEAR(CURRENT_DATE() - INTERVAL 1 MONTH)", nativeQuery = true)
    Long countClientesMesAnterior();

    Optional<Cliente> findByCorreo(String correo);
}
