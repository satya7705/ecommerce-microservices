package com.ecommerce.cart.model;
import lombok.*;
import java.math.BigDecimal;
import java.util.*;
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class Cart {
    private String userId;
    private List<CartItem> items = new ArrayList<>();
    private BigDecimal totalAmount;
    public BigDecimal calculateTotal(){
        totalAmount = items.stream().map(CartItem::getTotalPrice).reduce(BigDecimal.ZERO, BigDecimal::add);
        return totalAmount;
    }
}
