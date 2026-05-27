package com.codigo.restaurante.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.codigo.restaurante.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    // Esto genera: SELECT * FROM products WHERE categoria = ?
    List<Product> findByCategoria(String categoria);
}