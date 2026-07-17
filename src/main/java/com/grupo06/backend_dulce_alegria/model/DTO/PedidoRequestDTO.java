package com.grupo06.backend_dulce_alegria.model.DTO;

import java.util.List;

public record PedidoRequestDTO(List<ItemPedidoDTO> items) {
    public record ItemPedidoDTO(int id_producto, int cantidad) {}
}
