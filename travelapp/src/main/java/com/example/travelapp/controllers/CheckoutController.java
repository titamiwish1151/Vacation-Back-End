package com.example.travelapp.controllers;

import org.springframework.web.bind.annotation.*;
import com.example.travelapp.DTO.PurchaseDTO;
import com.example.travelapp.DTO.PurchaseResponse;
import com.example.travelapp.services.CheckoutService;

@RestController
@RequestMapping("/api/checkout")
@CrossOrigin(origins = "*")
public class CheckoutController {

    private final CheckoutService checkoutService;

    public CheckoutController(CheckoutService checkoutService) {
        this.checkoutService = checkoutService;
    }

    @PostMapping("/purchase")
    public PurchaseResponse placeOrder(@RequestBody PurchaseDTO purchase) {
        return checkoutService.placeOrder(purchase);
    }
}


//mvnw.cmd spring-boot:run  #Windows
