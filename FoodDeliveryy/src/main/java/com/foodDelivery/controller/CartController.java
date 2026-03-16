package com.foodDelivery.controller;


import com.foodDelivery.dto.CartItemRequest;
import com.foodDelivery.dto.CartResponse;
import com.foodDelivery.entity.Cart;
import com.foodDelivery.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @PreAuthorize("hasRole('CUSTOMER')")
    @GetMapping
    public ResponseEntity<CartResponse> viewCart(){
        return ResponseEntity.ok(cartService.viewCart());
    }

    @PreAuthorize("hasRole('CUSTOMER')")
    @PostMapping("/items")
    public ResponseEntity<?> addItem(@RequestBody CartItemRequest request){
        try {
            return ResponseEntity.ok(cartService.addItemToCart(request));
        }catch(RuntimeException e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PreAuthorize("hasRole('CUSTOMER')")
    @PutMapping("/items/{cartItemId}")
    public ResponseEntity<?> updateQuanitity(@PathVariable Long cartItemId,@RequestParam int quantity){
        try {
            return ResponseEntity.ok(cartService.updateItemQuantity(cartItemId, quantity));
        }catch (RuntimeException e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PreAuthorize(("hasRole('CUSTOMER')"))
    @DeleteMapping("/items/{cartItemId}")
    public ResponseEntity<?> deleteItem(@PathVariable Long cartItemId){
        try {
            return ResponseEntity.ok(cartService.removeItemFromCart(cartItemId));
        }catch(RuntimeException e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PreAuthorize(("hasRole('CUSTOMER')"))
    @DeleteMapping
    public ResponseEntity<String> clearCart(){
        cartService.clearCart();
        return ResponseEntity.ok("Cart Cleared Successfully");
    }

}
