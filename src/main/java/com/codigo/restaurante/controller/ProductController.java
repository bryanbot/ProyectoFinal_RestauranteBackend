package com.codigo.restaurante.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.codigo.restaurante.entity.Product;
import com.codigo.restaurante.repository.ProductRepository;

@RestController
@RequestMapping("/api/v1/products")
@CrossOrigin(origins = "*") // En producción, especifica la URL de tu frontend
public class ProductController {

    @Autowired
    private ProductRepository repository;

    @GetMapping
    public List<Product> getProducts(@RequestParam(required = false) String categoria) {
        if (categoria != null && !categoria.isEmpty()) {
            return repository.findByCategoria(categoria);
        }
        return repository.findAll();
    }

    @PostMapping
    public Product create(@RequestBody Product product) {
        return repository.save(product);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Product> update(@PathVariable Long id, @RequestBody Product details) {
        return repository.findById(id)
            .map(product -> {
                product.setNombre(details.getNombre());
                product.setDescripcion(details.getDescripcion());
                product.setPrecio(details.getPrecio());
                product.setCategoria(details.getCategoria());
                return ResponseEntity.ok(repository.save(product));
            })
            .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        return repository.findById(id)
            .map(product -> {
                repository.delete(product);
                return new ResponseEntity<Void>(HttpStatus.OK);
            })
            .orElse(ResponseEntity.notFound().build());
    }
}