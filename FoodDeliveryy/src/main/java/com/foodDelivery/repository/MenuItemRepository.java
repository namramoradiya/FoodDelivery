package com.foodDelivery.repository;

import com.foodDelivery.entity.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MenuItemRepository extends JpaRepository<MenuItem,Long> {
        List<MenuItem> findByRestaurantId(Long id);
}
