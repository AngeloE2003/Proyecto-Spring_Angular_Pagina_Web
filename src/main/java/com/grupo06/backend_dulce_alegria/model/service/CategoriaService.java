package com.grupo06.backend_dulce_alegria.model.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.grupo06.backend_dulce_alegria.model.entity.Categoria;
import com.grupo06.backend_dulce_alegria.model.repository.CategoriaRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoriaService implements ICategoriaService{
    
    private final CategoriaRepository categoriaRepository;
    @Override
    public List<Categoria> cargarCategorias() {
        return categoriaRepository.findAll();
    }
}
