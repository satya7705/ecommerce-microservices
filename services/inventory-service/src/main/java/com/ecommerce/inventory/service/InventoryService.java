package com.ecommerce.inventory.service;
import com.ecommerce.inventory.entity.Inventory;
import com.ecommerce.inventory.repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
@Service @RequiredArgsConstructor @Slf4j
public class InventoryService {
    private final InventoryRepository repo;
    private final KafkaTemplate<String,Object> kafka;
    public Inventory add(Inventory inv){ return repo.save(inv); }
    public Inventory getByProductId(String pid){ return repo.findByProductId(pid).orElseThrow(()->new RuntimeException("Not found: "+pid)); }
    public boolean isInStock(String pid, int qty){ return repo.findByProductId(pid).map(i->i.getAvailableQuantity()>=qty).orElse(false); }
    public Inventory updateStock(String pid, int delta){
        Inventory inv=getByProductId(pid); inv.setQuantity(inv.getQuantity()+delta); Inventory saved=repo.save(inv);
        if(saved.getLowStockThreshold()!=null && saved.getQuantity()<=saved.getLowStockThreshold()){
            kafka.send("inventory.low", Map.of("productId",pid,"quantity",saved.getQuantity()));
            log.warn("Low stock: {}", pid);
        }
        return saved;
    }
    public List<Inventory> getLowStock(){ return repo.findByQuantityLessThanEqual(10); }
}
