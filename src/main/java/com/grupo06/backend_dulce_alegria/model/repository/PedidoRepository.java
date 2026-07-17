package com.grupo06.backend_dulce_alegria.model.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.grupo06.backend_dulce_alegria.model.entity.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido,Integer>{

    
    @Query(value = "SELECT COUNT(*) FROM pedidos WHERE MONTH(fecha_pedido) = MONTH(CURRENT_DATE()) AND YEAR(fecha_pedido) = YEAR(CURRENT_DATE())", nativeQuery = true)
    Long countPedidosMesActual();



    @Query(value = "SELECT COUNT(*) FROM pedidos WHERE MONTH(fecha_pedido) = MONTH(CURRENT_DATE() - INTERVAL 1 MONTH) AND YEAR(fecha_pedido) = YEAR(CURRENT_DATE() - INTERVAL 1 MONTH)", nativeQuery = true)
    Long countPedidosMesAnterior();


    @Query(value = "SELECT COALESCE(SUM(total), 0) FROM pedidos WHERE estado != 'CANCELADO' AND MONTH(fecha_pedido) = MONTH(CURRENT_DATE()) AND YEAR(fecha_pedido) = YEAR(CURRENT_DATE())", nativeQuery = true)
    Double sumIngresosMesActual();



    @Query(value = "SELECT COALESCE(SUM(total), 0) FROM pedidos WHERE estado != 'CANCELADO' AND MONTH(fecha_pedido) = MONTH(CURRENT_DATE() - INTERVAL 1 MONTH) AND YEAR(fecha_pedido) = YEAR(CURRENT_DATE() - INTERVAL 1 MONTH)", nativeQuery = true)
    Double sumIngresosMesAnterior();


    @Query(value = "SELECT COUNT(*) FROM clientes", nativeQuery = true)
    Long countClientesActivos();

    @Query(value = "SELECT p.nombre FROM detalle_pedidos dp " +
                   "JOIN productos p ON dp.id_producto = p.id_producto " +
                   "GROUP BY p.id_producto, p.nombre " +
                   "ORDER BY SUM(dp.cantidad) DESC LIMIT 1", nativeQuery = true)
    String findProductoEstrella();


    @Query(value = "SELECT c.nombre, c.icono, c.color, SUM(dp.cantidad) as cantidad " +
                   "FROM detalle_pedidos dp " +
                   "JOIN productos p ON dp.id_producto = p.id_producto " +
                   "JOIN categorias c ON p.id_categoria = c.id_categoria " +
                   "GROUP BY c.id_categoria, c.nombre, c.icono, c.color", nativeQuery = true)
    List<Object[]> obtenerVentasPorCategoria();

    @Query(value = "SELECT MONTH(fecha_pedido) as mes, SUM(total) as ventas " +
                   "FROM pedidos " +
                   "WHERE estado != 'CANCELADO' AND YEAR(fecha_pedido) = YEAR(CURRENT_DATE()) " +
                   "GROUP BY MONTH(fecha_pedido) " +
                   "ORDER BY MONTH(fecha_pedido)", nativeQuery = true)
    List<Object[]> obtenerVentasMensuales();


    @Query(value = "SELECT p.id_pedido, c.nombre_completo as cliente, " +
                   "GROUP_CONCAT(prod.nombre SEPARATOR ', ') as productos, " +
                   "p.total, p.estado " +
                   "FROM pedidos p " +
                   "JOIN clientes c ON p.id_cliente = c.id_cliente " +
                   "JOIN detalle_pedidos dp ON p.id_pedido = dp.id_pedido " +
                   "JOIN productos prod ON dp.id_producto = prod.id_producto " +
                   "GROUP BY p.id_pedido, c.nombre_completo, p.total, p.estado " +
                   "ORDER BY p.fecha_pedido DESC", nativeQuery = true)
    List<Object[]> findPedidosRecientes();
}
