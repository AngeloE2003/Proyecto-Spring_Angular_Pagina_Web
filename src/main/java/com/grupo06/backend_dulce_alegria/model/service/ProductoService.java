package com.grupo06.backend_dulce_alegria.model.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.grupo06.backend_dulce_alegria.model.entity.Producto;
import com.grupo06.backend_dulce_alegria.model.repository.ProductoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductoService implements IProductoService{
    private final ProductoRepository productoRepository;
    @Override
    public List<Producto> cargarProductos(){
        return productoRepository.findAll();
    }

    @Override
    public List<Producto> cargarPorCategoria(Integer id_categoria){
        return productoRepository.buscarPorCategoria(id_categoria);
    }
}
