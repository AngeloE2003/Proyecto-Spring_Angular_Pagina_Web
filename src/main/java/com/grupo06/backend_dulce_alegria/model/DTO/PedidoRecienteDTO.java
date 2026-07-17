package com.grupo06.backend_dulce_alegria.model.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PedidoRecienteDTO {
    private Long id;
    private String cliente;
    private String producto;
    private Double total;
    private String estado;
}
