package com.ecommerce.product.service;
import com.ecommerce.product.entity.Product;
import com.ecommerce.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
@Service @RequiredArgsConstructor
public class ProductService {
    private final ProductRepository repo;
    public Product create(Product p){ p.setCreatedAt(LocalDateTime.now()); return repo.save(p); }
    public List<Product> getAll(){ return repo.findByActiveTrue(); }
    public Product getById(String id){ return repo.findById(id).orElseThrow(()->new RuntimeException("Product not found: "+id)); }
    public List<Product> getByCategory(String cat){ return repo.findByCategory(cat); }
    public List<Product> search(String q){ return repo.findByNameContainingIgnoreCase(q); }
    public Product update(String id, Product p){ Product e=getById(id); e.setName(p.getName()); e.setDescription(p.getDescription()); e.setPrice(p.getPrice()); e.setStock(p.getStock()); e.setCategory(p.getCategory()); return repo.save(e); }
    public void delete(String id){ Product p=getById(id); p.setActive(false); repo.save(p); }
}
