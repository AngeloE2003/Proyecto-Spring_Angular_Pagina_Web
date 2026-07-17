package com.grupo06.backend_dulce_alegria.model.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.grupo06.backend_dulce_alegria.model.entity.DetallePedido;
import com.grupo06.backend_dulce_alegria.model.repository.DetallePedidoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DetallePedidoService implements IDetallePedidoService{
    private final DetallePedidoRepository detallePedidoRepository; 
    @Override
    public List<DetallePedido> cargarDetallePedidos() {
        return detallePedidoRepository.findAll();
    }

}
