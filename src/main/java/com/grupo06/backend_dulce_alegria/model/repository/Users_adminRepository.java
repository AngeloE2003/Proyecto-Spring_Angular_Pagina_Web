package com.grupo06.backend_dulce_alegria.model.repository;

import org.springframework.data.jpa.repository.JpaRepository;


import com.grupo06.backend_dulce_alegria.model.entity.Users_admin;
import java.util.Optional;



public interface Users_adminRepository extends JpaRepository<Users_admin,Integer> {
    Optional<Users_admin> findByCorreo(String correo);    
}
