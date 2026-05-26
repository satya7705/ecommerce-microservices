package com.ecommerce.order.service;
import com.ecommerce.order.entity.*;
import com.ecommerce.order.event.OrderEvent;
import com.ecommerce.order.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import java.util.List;
@Service @RequiredArgsConstructor @Slf4j
public class OrderService {
    private final OrderRepository repo;
    private final KafkaTemplate<String,Object> kafka;
    public Order create(Order o){
        o.setStatus(OrderStatus.PENDING);
        if(o.getItems()!=null) o.getItems().forEach(i->i.setOrder(o));
        Order saved=repo.save(o);
        kafka.send("order.created", OrderEvent.builder().orderId(saved.getId()).userId(saved.getUserId()).eventType("ORDER_CREATED").totalAmount(saved.getTotalAmount()).build());
        log.info("Order created: {}", saved.getId());
        return saved;
    }
    public List<Order> getByUser(String userId){ return repo.findByUserId(userId); }
    public Order getById(Long id){ return repo.findById(id).orElseThrow(()->new RuntimeException("Order not found: "+id)); }
    public Order updateStatus(Long id, OrderStatus status){
        Order o=getById(id); o.setStatus(status); Order saved=repo.save(o);
        kafka.send("order.status.updated", OrderEvent.builder().orderId(saved.getId()).userId(saved.getUserId()).eventType("ORDER_"+status.name()).totalAmount(saved.getTotalAmount()).build());
        return saved;
    }
}
