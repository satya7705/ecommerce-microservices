package com.ecommerce.product.entity;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.math.BigDecimal;
import java.time.LocalDateTime;
@Document(collection="products") @Data @Builder @NoArgsConstructor @AllArgsConstructor
public class Product {
    @Id private String id;
    private String name, description, category, imageUrl, sku;
    private BigDecimal price;
    private Integer stock;
    private boolean active=true;
    private LocalDateTime createdAt;
}
