package com.app.ecom.controller;


import com.app.ecom.dto.CartItemRequest;
import com.app.ecom.model.CartItem;
import com.app.ecom.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.http.HttpResponse;
import java.util.List;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;
    @PostMapping
    public ResponseEntity<String>addToCart(@RequestHeader("X-User-ID")String userId, @RequestBody CartItemRequest request){
       if( !cartService.addToCart(userId,request)){
           return ResponseEntity.badRequest().body("Product out of stock or user not found or product does not exist");
       }
        return ResponseEntity.status(HttpStatus.CREATED).build();

    }

    @DeleteMapping("/items/{productId}")
    public ResponseEntity<Void>removeFromCart(@RequestHeader("X-User-ID")String userId,@PathVariable Long productId){
        // Implementation for removing item from cart can be added here
        boolean deleted=cartService.deleteFromCart(userId,productId);
        return deleted?ResponseEntity.noContent().build():ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<List<CartItem>>getCart(@RequestHeader("X-User-ID")String userId){
        return ResponseEntity.ok(cartService.getCart(userId));
    }
}
