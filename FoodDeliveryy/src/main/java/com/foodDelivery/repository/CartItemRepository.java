package com.foodDelivery.repository;
import com.foodDelivery.entity.Cart;
import com.foodDelivery.entity.CartItem;
import com.foodDelivery.entity.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {

    // Used to check if this item already exists in the cart
    Optional<CartItem> findByCartAndMenuItem(Cart cart, MenuItem menuItem);
}
