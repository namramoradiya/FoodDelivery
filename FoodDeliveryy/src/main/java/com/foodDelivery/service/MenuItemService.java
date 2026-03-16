package com.foodDelivery.service;

import com.foodDelivery.entity.MenuItem;
import com.foodDelivery.entity.Restaurant;
import com.foodDelivery.repository.MenuItemRepository;
import com.foodDelivery.repository.RestaurantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MenuItemService {

    @Autowired
    private MenuItemRepository menuItemRepository;

    @Autowired
    private RestaurantRepository restaurantRepository;


    public MenuItem createMenuItem(Long restaurantId,MenuItem menuItem){
        Restaurant restaurant=restaurantRepository.findById(restaurantId).orElseThrow(() -> new RuntimeException("No Restaurants Found"));
        menuItem.setRestaurant(restaurant);
        return menuItemRepository.save(menuItem);
    }

    public List<MenuItem> getMenuByRestaurant(Long restaurantId){
        return menuItemRepository.findByRestaurantId(restaurantId);
    }
    public void deleteMenuItem(Long id){
        menuItemRepository.deleteById(id);
    }
}
