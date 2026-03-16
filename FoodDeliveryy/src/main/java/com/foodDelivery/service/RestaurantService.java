package com.foodDelivery.service;


import com.foodDelivery.entity.Restaurant;
import com.foodDelivery.entity.User;
import com.foodDelivery.repository.RestaurantRepository;
import com.foodDelivery.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RestaurantService {

    @Autowired
    private RestaurantRepository restaurantRepository;

    @Autowired
    private UserRepository userRepository;

    public Restaurant createRestaurant(Restaurant restaurant){
        Authentication authentication= SecurityContextHolder.getContext().getAuthentication();
        String email=authentication.getName();
        User owner=userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
        restaurant.setOwner(owner);
        return restaurantRepository.save(restaurant);
    }
    public List<Restaurant> findAllRestaurants(){
        return restaurantRepository.findAll();
    }
    public Restaurant findRestaurantById(Long id){
        return restaurantRepository.findById(id).orElseThrow(() -> new RuntimeException("Restaurant Not Found"));
    }
    public void deleteRestaurantById(Long id){
        restaurantRepository.deleteById(id);
    }
}
