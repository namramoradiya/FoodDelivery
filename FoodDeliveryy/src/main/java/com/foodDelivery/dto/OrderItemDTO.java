package com.foodDelivery.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.List;

@Data
public class OrderItemDTO {
    @NotNull(message="Menu Item ID is required")
    private Long menuItemId;

    @NotNull(message="Item Name is required")
    private String itemName;

    @NotBlank(message="Delivery Address is Required")
    private String deliveryAddress;

    private Double deliveryLat;
    private Double deliveryLng;

    private String deliveryInstructions;

    @NotNull
    private BigDecimal deliveryFee;

    @Valid
    @Size(min=1,message="Order must have must have atleast one item")
    private List<OrderItemDTO> items;


}
