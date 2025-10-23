package com.example.travelapp.DTO;

import java.util.List;

import com.example.travelapp.entities.Cart;
import com.example.travelapp.entities.CartItem;
import com.example.travelapp.entities.Customer;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PurchaseDTO {
  
    @NotNull(message = "Customer information is required")
    private Customer customer;
    
   
    @NotNull(message = "Order information is required")
    private Cart cart;
    
  
    @NotEmpty(message = "Cart items cannot be empty")
    private List<CartItem> cartItems;
    
    private double packagePrice;
    private int partySize;
}