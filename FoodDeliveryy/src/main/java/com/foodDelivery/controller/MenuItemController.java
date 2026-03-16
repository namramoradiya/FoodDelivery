package com.foodDelivery.controller;

import com.foodDelivery.entity.MenuItem;
import com.foodDelivery.service.MenuItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/menu")
@RequiredArgsConstructor
public class MenuItemController {

    private final MenuItemService menuItemService;

    @PreAuthorize("hasRole('RESTAURANT_OWNER')")
    @PostMapping("/restaurant/{restaurantId}")
    public ResponseEntity<?> addMenuItem(
            @PathVariable Long restaurantId,
            @RequestBody MenuItem menuItem) {

        try {
            MenuItem savedItem = menuItemService.createMenuItem(restaurantId, menuItem);

            return ResponseEntity.status(201).body(savedItem);

        } catch (RuntimeException e) {

            return ResponseEntity.status(404)
                    .body("Restaurant not found: " + e.getMessage());

        } catch (Exception e) {

            return ResponseEntity.internalServerError()
                    .body("Error adding menu item");
        }
    }

    @GetMapping("/restaurant/{restaurantId}")
    public ResponseEntity<?> getMenuByRestaurant(@PathVariable Long restaurantId) {

        try {
            List<MenuItem> menuItems = menuItemService.getMenuByRestaurant(restaurantId);

            return ResponseEntity.ok(menuItems);

        } catch (Exception e) {

            return ResponseEntity.internalServerError()
                    .body("Error fetching menu items");
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteMenuItem(@PathVariable Long id) {

        try {
            menuItemService.deleteMenuItem(id);

            return ResponseEntity.ok("Menu item deleted successfully");

        } catch (Exception e) {

            return ResponseEntity.internalServerError()
                    .body("Error deleting menu item");
        }
    }
}