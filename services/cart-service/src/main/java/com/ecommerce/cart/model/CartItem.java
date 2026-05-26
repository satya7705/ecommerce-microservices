package com.ecommerce.cart.model;
import lombok.*;
import java.math.BigDecimal;
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class CartItem {
    private String productId, productName;
    private Integer quantity;
    private BigDecimal price, totalPrice;
}
