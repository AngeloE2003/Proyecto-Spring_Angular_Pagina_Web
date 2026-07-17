package com.grupo06.backend_dulce_alegria.model.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.grupo06.backend_dulce_alegria.model.entity.Producto;

public interface ProductoRepository extends JpaRepository<Producto,Integer> {

    @Query("SELECT p FROM Producto p WHERE p.categoria.id_categoria = :id")
    List<Producto> buscarPorCategoria(@Param("id") Integer idCategoria);

    @Query(value = "SELECT COALESCE(SUM(stock), 0) FROM productos", nativeQuery = true)
    Long sumStockTotal();

    @Query(value = "SELECT COUNT(*) FROM productos WHERE stock <= 10", nativeQuery = true)
    Long countStockBajo();
}
