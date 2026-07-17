package com.grupo06.backend_dulce_alegria.model.service;

import java.util.List;
import com.grupo06.backend_dulce_alegria.model.entity.Categoria;

public interface ICategoriaService {
    public List<Categoria> cargarCategorias();
}
