package com.grupo06.backend_dulce_alegria.model.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "detalle_pedidos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DetallePedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_detalle;
    private int cantidad;   
    private Double precio_unitario;
    

    @ManyToOne
    @JoinColumn(name = "id_pedido")
    private Pedido pedido;


    @ManyToOne
    @JoinColumn(name = "id_producto")
    private Producto producto;
}
