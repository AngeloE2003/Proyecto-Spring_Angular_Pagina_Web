package com.grupo06.backend_dulce_alegria.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.grupo06.backend_dulce_alegria.model.DTO.CategoriaStatsDTO;
import com.grupo06.backend_dulce_alegria.model.DTO.DashboardKpiDTO;
import com.grupo06.backend_dulce_alegria.model.DTO.PedidoRecienteDTO;
import com.grupo06.backend_dulce_alegria.model.DTO.VentaMensualDTO;
import com.grupo06.backend_dulce_alegria.model.service.DashboardService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "http://localhost:4200")
@RequiredArgsConstructor
public class DashboardController {
    private final DashboardService dashboardService;

    @GetMapping("/kpis")
    public ResponseEntity<DashboardKpiDTO> cargarDashboardKpis() {
        return ResponseEntity.ok(dashboardService.obtenerResumenKpis());
    }

    @GetMapping("/categorias")
    public ResponseEntity<List<CategoriaStatsDTO>> cargarCategoriasStats() {
        return ResponseEntity.ok(dashboardService.obtenerStatsCategorias());
    }

    @GetMapping("/ventas")
    public ResponseEntity<List<VentaMensualDTO>> cargarVentasMensuales() {
        return ResponseEntity.ok(dashboardService.obtenerGraficaVentas());
    }

    @GetMapping("/pedidos-recientes")
    public ResponseEntity<List<PedidoRecienteDTO>> cargarPedidosRecientes() {
        return ResponseEntity.ok(dashboardService.obtenerPedidosRecientes());
    }

    
}
