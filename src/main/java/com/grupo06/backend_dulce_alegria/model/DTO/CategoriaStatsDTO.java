package com.grupo06.backend_dulce_alegria.model.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoriaStatsDTO {
    private String nombre;
    private String icono; 
    private String color; 
    private Long cantidad;
}
