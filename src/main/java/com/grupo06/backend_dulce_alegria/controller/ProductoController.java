package com.grupo06.backend_dulce_alegria.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.grupo06.backend_dulce_alegria.model.entity.Producto;
import com.grupo06.backend_dulce_alegria.model.service.ProductoService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/productos")
@CrossOrigin(origins = "http://localhost:4200")
@RequiredArgsConstructor
public class ProductoController {
    private final ProductoService productoService;

    @GetMapping
    public ResponseEntity<List<Producto>> cargar(){
        return ResponseEntity.ok(productoService.cargarProductos());
    }

    @GetMapping("/producto/{id}")
    public ResponseEntity<List<Producto>> cargarPorCategoria(@PathVariable("id") Integer id_Categoria){
        return ResponseEntity.ok(productoService.cargarPorCategoria(id_Categoria));
    }
}
