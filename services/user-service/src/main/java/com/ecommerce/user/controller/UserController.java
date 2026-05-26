package com.ecommerce.user.controller;
import com.ecommerce.user.entity.UserProfile;
import com.ecommerce.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/users") @RequiredArgsConstructor
public class UserController {
    private final UserService service;
    @PostMapping public ResponseEntity<UserProfile> create(@RequestBody UserProfile u){ return ResponseEntity.status(201).body(service.create(u)); }
    @GetMapping public ResponseEntity<List<UserProfile>> getAll(){ return ResponseEntity.ok(service.getAll()); }
    @GetMapping("/{id}") public ResponseEntity<UserProfile> getById(@PathVariable Long id){ return ResponseEntity.ok(service.getById(id)); }
    @GetMapping("/username/{username}") public ResponseEntity<UserProfile> getByUsername(@PathVariable String username){ return ResponseEntity.ok(service.getByUsername(username)); }
    @PutMapping("/{id}") public ResponseEntity<UserProfile> update(@PathVariable Long id, @RequestBody UserProfile u){ return ResponseEntity.ok(service.update(id,u)); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){ service.delete(id); return ResponseEntity.noContent().build(); }
    @GetMapping("/health") public ResponseEntity<String> health(){ return ResponseEntity.ok("User service running"); }
}
