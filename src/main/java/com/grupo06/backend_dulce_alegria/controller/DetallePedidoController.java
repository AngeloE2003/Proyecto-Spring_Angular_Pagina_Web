package com.grupo06.backend_dulce_alegria.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.grupo06.backend_dulce_alegria.model.entity.DetallePedido;
import com.grupo06.backend_dulce_alegria.model.service.DetallePedidoService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/detalle-pedidos")
@CrossOrigin(origins = "http://localhost:4200")
@RequiredArgsConstructor
public class DetallePedidoController {
    private final DetallePedidoService detallePedidoService;

        @GetMapping
        public ResponseEntity<List<DetallePedido>> cargar(){
            return ResponseEntity.ok(detallePedidoService.cargarDetallePedidos());
        }
}
