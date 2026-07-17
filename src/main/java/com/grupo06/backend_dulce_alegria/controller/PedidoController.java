package com.grupo06.backend_dulce_alegria.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.grupo06.backend_dulce_alegria.model.DTO.PedidoRequestDTO;
import com.grupo06.backend_dulce_alegria.model.entity.Pedido;
import com.grupo06.backend_dulce_alegria.model.service.PedidoService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/pedidos")
@CrossOrigin(origins = "http://localhost:4200")
@RequiredArgsConstructor
public class PedidoController {
    private final PedidoService pedidoService;

    @GetMapping
    public ResponseEntity<List<Pedido>> cargar(){
        return ResponseEntity.ok(pedidoService.cargarPedidos());
    }

    @PostMapping
    public ResponseEntity<Pedido> crear(@RequestBody PedidoRequestDTO request, Authentication authentication){

        String correoCliente = authentication.getName();
        Pedido pedido = pedidoService.crearPedido(correoCliente, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(pedido);
    }
}