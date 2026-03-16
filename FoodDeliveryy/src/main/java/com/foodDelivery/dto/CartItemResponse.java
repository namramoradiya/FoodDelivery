package com.foodDelivery.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class CartItemResponse {
    private Long cartItemId;
    private Long menuItemId;
    private String menuItemName;
    private double price;
    private int quantity;
    private double subTotal;
}
