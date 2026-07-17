package com.grupo06.backend_dulce_alegria.model.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.grupo06.backend_dulce_alegria.model.entity.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria,Integer> {

}
