package com.ecommerce.shipping.repository;
import com.ecommerce.shipping.entity.Shipment;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;
import java.util.Optional;
public interface ShipmentRepository extends MongoRepository<Shipment,String> {
    Optional<Shipment> findByOrderId(Long orderId);
    Optional<Shipment> findByTrackingNumber(String trackingNumber);
    List<Shipment> findByUserId(String userId);
}
