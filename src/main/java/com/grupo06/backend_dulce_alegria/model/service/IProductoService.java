package com.grupo06.backend_dulce_alegria.model.service;

import java.util.List;

import com.grupo06.backend_dulce_alegria.model.entity.Producto;

public interface IProductoService {
    public List<Producto> cargarProductos();

    public List<Producto> cargarPorCategoria(Integer id_categoria);
}
