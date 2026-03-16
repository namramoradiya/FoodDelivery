package com.foodDelivery.controller;


import com.foodDelivery.entity.Restaurant;
import com.foodDelivery.service.RestaurantService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/restaurants")
@RequiredArgsConstructor
public class RestaurantController {

    @Autowired
    private RestaurantService restaurantService;

    @PreAuthorize("hasRole('RESTAURANT_OWNER')")
    @PostMapping
    public Restaurant createRestaurant(@RequestBody Restaurant restaurant){
        return restaurantService.createRestaurant(restaurant);
    }

    @PreAuthorize("hasAnyRole('CUSTOMER','RESTAURANT_OWNER')")
    @GetMapping
    public List<Restaurant> getAllRestaurants(){
        return restaurantService.findAllRestaurants();
    }
    @GetMapping("/{id}")
    public Restaurant findRestaurantBuId(@PathVariable Long id){
        return restaurantService.findRestaurantById(id);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteRestaurant(@PathVariable Long id){
        restaurantService.deleteRestaurantById(id);
        return ResponseEntity.ok("Restaurant Deleted Successfully");
    }
}
