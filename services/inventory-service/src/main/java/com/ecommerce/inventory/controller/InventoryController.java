package com.ecommerce.inventory.controller;
import com.ecommerce.inventory.entity.Inventory;
import com.ecommerce.inventory.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
@RestController @RequestMapping("/api/inventory") @RequiredArgsConstructor
public class InventoryController {
    private final InventoryService service;
    @PostMapping public ResponseEntity<Inventory> add(@RequestBody Inventory inv){ return ResponseEntity.status(201).body(service.add(inv)); }
    @GetMapping("/{productId}") public ResponseEntity<Inventory> get(@PathVariable String productId){ return ResponseEntity.ok(service.getByProductId(productId)); }
    @GetMapping("/{productId}/check") public ResponseEntity<Map<String,Object>> check(@PathVariable String productId, @RequestParam int qty){ return ResponseEntity.ok(Map.of("inStock",service.isInStock(productId,qty))); }
    @PatchMapping("/{productId}/stock") public ResponseEntity<Inventory> updateStock(@PathVariable String productId, @RequestParam int delta){ return ResponseEntity.ok(service.updateStock(productId,delta)); }
    @GetMapping("/low-stock") public ResponseEntity<List<Inventory>> lowStock(){ return ResponseEntity.ok(service.getLowStock()); }
    @GetMapping("/health") public ResponseEntity<String> health(){ return ResponseEntity.ok("Inventory service running"); }
}
