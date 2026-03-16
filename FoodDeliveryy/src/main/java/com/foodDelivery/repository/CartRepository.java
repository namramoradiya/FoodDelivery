package com.foodDelivery.repository;

import com.foodDelivery.entity.Cart;
import com.foodDelivery.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CartRepository extends JpaRepository<Cart,Long> {
    Optional<Cart> findByUser(User user);
}
