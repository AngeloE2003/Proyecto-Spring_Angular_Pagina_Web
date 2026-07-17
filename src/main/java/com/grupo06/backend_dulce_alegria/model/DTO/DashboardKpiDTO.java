package com.grupo06.backend_dulce_alegria.model.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DashboardKpiDTO {
    private Long pedidosMes;
    private Double varPedidos;  
    private Double ingresosMes;
    private Double varIngresos;     
    private Long clientesActivos;
    private Double varClientes;     
    private String productoEstrella;
    private Long stockTotal;
    private Long stockBajo;
}
