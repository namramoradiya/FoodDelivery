package com.foodDelivery.service;

import com.foodDelivery.dto.CartItemRequest;
import com.foodDelivery.dto.CartItemRequest;
import com.foodDelivery.dto.CartItemResponse;
import com.foodDelivery.dto.CartResponse;
import com.foodDelivery.entity.Cart;
import com.foodDelivery.entity.CartItem;
import com.foodDelivery.entity.MenuItem;
import com.foodDelivery.entity.User;
import com.foodDelivery.repository.CartItemRepository;
import com.foodDelivery.repository.CartRepository;
import com.foodDelivery.repository.MenuItemRepository;
import com.foodDelivery.repository.UserRepository;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CartService {
    private final UserRepository userRepository;
    private final CartRepository cartRepository;
    private final MenuItemRepository menuItemRepository;
    private final CartItemRepository cartItemRepository;
    @Autowired
    private EntityManager entityManager;

    public Cart getOrCreateCart(){
        User user=isLoggedInUser();
        return cartRepository.findByUser(user).orElseGet(() -> {
            Cart newCart = Cart.builder().user(user).build();
            return cartRepository.save(newCart);
        });
    }

    @Transactional
    public CartResponse addItemToCart(CartItemRequest request){
        if(request.getQuantity() <= 0){
            throw new RuntimeException("Quantity Must be greater than 0");
        }
        Cart cart=getOrCreateCart();
        MenuItem menuItem=menuItemRepository.findById(request.getMenuItemId()).orElseThrow(() -> new RuntimeException("Menu Not Found"));

        if(!menuItem.isAvailable()){
            throw new RuntimeException("'"+menuItem.getName()+"' is currently unavailable");
        }

        if(!cart.getCartItems().isEmpty()){
            Long existingRestaurnatId = cart.getCartItems()
                    .get(0)
                    .getMenuItem()
                    .getRestaurant()
                    .getId();

            Long newRestaurantId = menuItem.getRestaurant().getId();

            if(!existingRestaurnatId.equals(newRestaurantId)){
                throw new RuntimeException(
                        "Your cart has Already Items fromv '"
                        + cart.getCartItems().get(0).getMenuItem().getRestaurant().getName()
                        +"'. Clear your cart before ordering from the different Restaurant."
                );
            }
        }

        cartItemRepository.findByCartAndMenuItem(cart,menuItem)
                .ifPresentOrElse(
                        existingItem -> {
                            existingItem.setQuantity(existingItem.getQuantity() + request.getQuantity());
                            cartItemRepository.save(existingItem);
                        },
                        () -> {
                            CartItem newItem= CartItem.builder()
                                    .cart(cart)
                                    .menuItem(menuItem)
                                    .quantity(request.getQuantity())
                                    .build();
                            cartItemRepository.save(newItem);
                        }
                        );
        entityManager.refresh(cart);
        return mapToCartResponse(cart);
    }

    public CartResponse removeItemFromCart(Long cartItemId){
        Cart cart=getOrCreateCart();
        CartItem item=cartItemRepository.findById(cartItemId).orElseThrow(() -> new RuntimeException("Cart Item Not Found"));

        if(!item.getCart().getId().equals(cart.getId())){
            throw new RuntimeException("Unauthorized this item does not belong to your cart");
        }
        cartItemRepository.delete(item);
        Cart updatedCart= cartRepository.findById(cart.getId()).orElseThrow();
        return mapToCartResponse(updatedCart);
    }

    public CartResponse updateItemQuantity(Long cartItemId,int quantity){
        Cart cart=getOrCreateCart();
        CartItem item=cartItemRepository.findById(cartItemId).orElseThrow(() -> new RuntimeException("Cart Item Not Found"));

        if(!item.getCart().getId().equals(cart.getId())){
            throw new RuntimeException("Unauthorized this Item does not belong to your cart");
        }
        if(quantity <=0 ) {
            cartItemRepository.delete(item);
        }else{
            item.setQuantity(quantity);
            cartItemRepository.save(item);
        }
        Cart updatedCart = cartRepository.findById(cart.getId()).orElseThrow();
        return mapToCartResponse(updatedCart);
    }

    public CartResponse viewCart(){
        return mapToCartResponse(getOrCreateCart());
    }

    public void clearCart(){
        Cart cart=getOrCreateCart();
        cart.getCartItems().clear();
        cartRepository.save(cart);
    }

    private User isLoggedInUser(){
        Authentication auth= SecurityContextHolder.getContext().getAuthentication();
        String email=auth.getName();
        return userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User Not Found"));
    }
    private CartResponse mapToCartResponse(Cart cart){
        List<CartItemResponse> itemResponses= cart.getCartItems().stream()
                .map(item -> CartItemResponse.builder()
                        .cartItemId(item.getId())
                        .menuItemId(item.getMenuItem().getId())
                        .menuItemName(item.getMenuItem().getName())
                        .price(item.getMenuItem().getPrice())
                        .quantity(item.getQuantity())
                        .subTotal(item.getMenuItem().getPrice() * item.getQuantity())
                        .build())
                .collect(Collectors.toList());

        Long restaurantId=null;
        String restaurantName=null;
        if(!cart.getCartItems().isEmpty()){
            var restaurant=cart.getCartItems().get(0).getMenuItem().getRestaurant();
            restaurantId=restaurant.getId();
            restaurantName=restaurant.getName();
        }

        return CartResponse.builder()
                .cartId(cart.getId())
                .restaurantId(restaurantId)
                .restaurantName(restaurantName)
                .items(itemResponses)
                .totalPrice(cart.getTotalPrice())
                .build();
    }
}
