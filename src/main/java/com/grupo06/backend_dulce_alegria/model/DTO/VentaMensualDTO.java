package com.grupo06.backend_dulce_alegria.model.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class VentaMensualDTO {
    private String mes;
    private Double ventas;
}
