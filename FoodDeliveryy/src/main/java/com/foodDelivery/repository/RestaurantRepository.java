package com.foodDelivery.repository;

import com.foodDelivery.entity.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RestaurantRepository  extends JpaRepository<Restaurant,Long> {
}
