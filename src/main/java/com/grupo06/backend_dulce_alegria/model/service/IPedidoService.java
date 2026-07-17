package com.grupo06.backend_dulce_alegria.model.service;

import java.util.List;

import com.grupo06.backend_dulce_alegria.model.DTO.PedidoRequestDTO;
import com.grupo06.backend_dulce_alegria.model.entity.Pedido;

public interface IPedidoService {
    public List<Pedido> cargarPedidos();
    public Pedido crearPedido(String correoCliente, PedidoRequestDTO request);
}
