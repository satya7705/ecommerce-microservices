package com.ecommerce.cart.service;
import com.ecommerce.cart.model.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.TimeUnit;
@Service @RequiredArgsConstructor @Slf4j
public class CartService {
    private final StringRedisTemplate redis;
    private final ObjectMapper mapper;
    private static final String CART_PREFIX = "cart:";
    public Cart getCart(String userId){
        String data = redis.opsForValue().get(CART_PREFIX+userId);
        if(data==null) return Cart.builder().userId(userId).items(new ArrayList<>()).totalAmount(BigDecimal.ZERO).build();
        try { return mapper.readValue(data, Cart.class); } catch(Exception e){ return Cart.builder().userId(userId).items(new ArrayList<>()).totalAmount(BigDecimal.ZERO).build(); }
    }
    public Cart addItem(String userId, CartItem item){
        Cart cart = getCart(userId);
        Optional<CartItem> existing = cart.getItems().stream().filter(i->i.getProductId().equals(item.getProductId())).findFirst();
        if(existing.isPresent()){ existing.get().setQuantity(existing.get().getQuantity()+item.getQuantity()); existing.get().setTotalPrice(existing.get().getPrice().multiply(BigDecimal.valueOf(existing.get().getQuantity()))); }
        else { item.setTotalPrice(item.getPrice().multiply(BigDecimal.valueOf(item.getQuantity()))); cart.getItems().add(item); }
        cart.calculateTotal(); saveCart(userId, cart); return cart;
    }
    public Cart removeItem(String userId, String productId){
        Cart cart=getCart(userId); cart.getItems().removeIf(i->i.getProductId().equals(productId)); cart.calculateTotal(); saveCart(userId, cart); return cart;
    }
    public void clearCart(String userId){ redis.delete(CART_PREFIX+userId); }
    private void saveCart(String userId, Cart cart){
        try { redis.opsForValue().set(CART_PREFIX+userId, mapper.writeValueAsString(cart), 7, TimeUnit.DAYS); } catch(Exception e){ log.error("Save cart failed: {}",e.getMessage()); }
    }
}
