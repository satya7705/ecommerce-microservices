package com.ecommerce.product.controller;
import com.ecommerce.product.entity.Product;
import com.ecommerce.product.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/products") @RequiredArgsConstructor
public class ProductController {
    private final ProductService service;
    @PostMapping public ResponseEntity<Product> create(@RequestBody Product p){ return ResponseEntity.status(201).body(service.create(p)); }
    @GetMapping public ResponseEntity<List<Product>> getAll(){ return ResponseEntity.ok(service.getAll()); }
    @GetMapping("/{id}") public ResponseEntity<Product> getById(@PathVariable String id){ return ResponseEntity.ok(service.getById(id)); }
    @GetMapping("/category/{cat}") public ResponseEntity<List<Product>> byCategory(@PathVariable String cat){ return ResponseEntity.ok(service.getByCategory(cat)); }
    @GetMapping("/search") public ResponseEntity<List<Product>> search(@RequestParam String q){ return ResponseEntity.ok(service.search(q)); }
    @PutMapping("/{id}") public ResponseEntity<Product> update(@PathVariable String id, @RequestBody Product p){ return ResponseEntity.ok(service.update(id,p)); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable String id){ service.delete(id); return ResponseEntity.noContent().build(); }
    @GetMapping("/health") public ResponseEntity<String> health(){ return ResponseEntity.ok("Product service running"); }
}
