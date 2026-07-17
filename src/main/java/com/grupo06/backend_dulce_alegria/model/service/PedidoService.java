package com.grupo06.backend_dulce_alegria.model.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.grupo06.backend_dulce_alegria.model.DTO.PedidoRequestDTO;
import com.grupo06.backend_dulce_alegria.model.entity.Cliente;
import com.grupo06.backend_dulce_alegria.model.entity.DetallePedido;
import com.grupo06.backend_dulce_alegria.model.entity.Pedido;
import com.grupo06.backend_dulce_alegria.model.entity.Producto;
import com.grupo06.backend_dulce_alegria.model.repository.ClienteRepository;
import com.grupo06.backend_dulce_alegria.model.repository.DetallePedidoRepository;
import com.grupo06.backend_dulce_alegria.model.repository.PedidoRepository;
import com.grupo06.backend_dulce_alegria.model.repository.ProductoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PedidoService implements IPedidoService{
    private final PedidoRepository pedidoRepository;
    private final DetallePedidoRepository detallePedidoRepository;
    private final ProductoRepository productoRepository;
    private final ClienteRepository clienteRepository;

    @Override
    public List<Pedido> cargarPedidos() {
        return pedidoRepository.findAll();
    }

    @Override
    public Pedido crearPedido(String correoCliente, PedidoRequestDTO request) {
        if (request.items() == null || request.items().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El pedido debe tener al menos un producto");
        }

        Cliente cliente = clienteRepository.findByCorreo(correoCliente)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Debes iniciar sesión para confirmar tu pedido"));

        double total = 0;
        for (PedidoRequestDTO.ItemPedidoDTO item : request.items()) {
            Producto producto = productoRepository.findById(item.id_producto())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado: " + item.id_producto()));
            total += producto.getPrecio() * item.cantidad();
        }

        Pedido pedido = new Pedido();
        pedido.setTotal(total);
        pedido.setEstado("PENDIENTE");
        pedido.setFecha_pedido(LocalDateTime.now());
        pedido.setCliente(cliente);
        Pedido pedidoGuardado = pedidoRepository.save(pedido);

        for (PedidoRequestDTO.ItemPedidoDTO item : request.items()) {
            Producto producto = productoRepository.findById(item.id_producto()).get();

            DetallePedido detalle = new DetallePedido();
            detalle.setCantidad(item.cantidad());
            detalle.setPrecio_unitario(producto.getPrecio());
            detalle.setPedido(pedidoGuardado);
            detalle.setProducto(producto);
            detallePedidoRepository.save(detalle);
        }

        return pedidoGuardado;
    }
}