package com.grupo06.backend_dulce_alegria.model.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.grupo06.backend_dulce_alegria.model.DTO.CategoriaStatsDTO;
import com.grupo06.backend_dulce_alegria.model.DTO.DashboardKpiDTO;
import com.grupo06.backend_dulce_alegria.model.DTO.PedidoRecienteDTO;
import com.grupo06.backend_dulce_alegria.model.DTO.VentaMensualDTO;
import com.grupo06.backend_dulce_alegria.model.repository.ClienteRepository;
import com.grupo06.backend_dulce_alegria.model.repository.PedidoRepository;
import com.grupo06.backend_dulce_alegria.model.repository.ProductoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DashboardService implements IDashboardService {

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final ProductoRepository productoRepository;

    @Override
    public DashboardKpiDTO obtenerResumenKpis() {



        Long clientesActivos = pedidoRepository.countClientesActivos();


        Long pedidosActual = pedidoRepository.countPedidosMesActual();
        Double ingresosActual = pedidoRepository.sumIngresosMesActual();
        Long clientesActual = clienteRepository.countClientesMesActual();
        String productoEstrella = pedidoRepository.findProductoEstrella();

    
        Long pedidosAnterior = pedidoRepository.countPedidosMesAnterior();
        Double ingresosAnterior = pedidoRepository.sumIngresosMesAnterior();
        Long clientesAnterior = clienteRepository.countClientesMesAnterior();

        Long stockTotal = productoRepository.sumStockTotal();
        Long stockBajo = productoRepository.countStockBajo();

      
        pedidosActual = (pedidosActual == null) ? 0L : pedidosActual;
        ingresosActual = (ingresosActual == null) ? 0.0 : ingresosActual;
        clientesActual = (clientesActual == null) ? 0L : clientesActual;
        
        pedidosAnterior = (pedidosAnterior == null) ? 0L : pedidosAnterior;
        ingresosAnterior = (ingresosAnterior == null) ? 0.0 : ingresosAnterior;
        clientesAnterior = (clientesAnterior == null) ? 0L : clientesAnterior;
        
        productoEstrella = (productoEstrella == null) ? "Sin ventas" : productoEstrella;

        stockTotal = (stockTotal == null) ? 0L : stockTotal;
        stockBajo = (stockBajo == null) ? 0L : stockBajo;


        Double varPedidos = calcularVariacion(pedidosActual.doubleValue(), pedidosAnterior.doubleValue());
        Double varIngresos = calcularVariacion(ingresosActual, ingresosAnterior);
        Double varClientes = calcularVariacion(clientesActual.doubleValue(), clientesAnterior.doubleValue());

        return new DashboardKpiDTO(
            pedidosActual, varPedidos, 
            ingresosActual, varIngresos, 
            clientesActivos, varClientes, 
            productoEstrella,stockTotal,stockBajo
        );
    }


    private Double calcularVariacion(Double actual, Double anterior) {
        if (anterior == null || anterior == 0) {

            return actual > 0 ? 100.0 : 0.0;
        }
        return ((actual - anterior) / anterior) * 100.0;
    }

    public List<CategoriaStatsDTO> obtenerStatsCategorias() {

        List<Object[]> resultados = pedidoRepository.obtenerVentasPorCategoria();
        List<CategoriaStatsDTO> stats = new ArrayList<>();
        
   
        for (Object[] fila : resultados) {
            String nombre = (String) fila[0];
            String icono = (String) fila[1]; // Viene de la BD
            String color = (String) fila[2]; // Viene de la BD
            Long cantidad = ((Number) fila[3]).longValue();
            
       
            icono = (icono != null) ? icono : "fa-box";
            color = (color != null) ? color : "#cccccc";
            
            stats.add(new CategoriaStatsDTO(nombre, icono, color, cantidad));
        }
        
        return stats;
    }

    public List<VentaMensualDTO> obtenerGraficaVentas() {
        List<Object[]> resultados = pedidoRepository.obtenerVentasMensuales();
        List<VentaMensualDTO> grafica = new ArrayList<>();
        

        String[] nombresMeses = {"", "Ene", "Feb", "Mar", "Abr", "May", "Jun", "Jul", "Ago", "Sep", "Oct", "Nov", "Dic"};

        for (Object[] fila : resultados) {
            int numeroMes = ((Number) fila[0]).intValue();
            String mesStr = nombresMeses[numeroMes];
            Double ventas = ((Number) fila[1]).doubleValue();
            
            grafica.add(new VentaMensualDTO(mesStr, ventas));
        }
        return grafica;
    }


    public List<PedidoRecienteDTO> obtenerPedidosRecientes() {
        List<Object[]> resultados = pedidoRepository.findPedidosRecientes();
        List<PedidoRecienteDTO> lista = new ArrayList<>();
        
        for (Object[] fila : resultados) {
            Long id = ((Number) fila[0]).longValue();
            String cliente = (String) fila[1];
            String producto = (String) fila[2]; // Nombres de productos concatenados
            Double total = ((Number) fila[3]).doubleValue();
            String estado = (String) fila[4];
            
            lista.add(new PedidoRecienteDTO(id, cliente, producto, total, estado));
        }
        return lista;
    }
}
