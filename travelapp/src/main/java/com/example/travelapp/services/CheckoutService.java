package com.example.travelapp.services;

import com.example.travelapp.DTO.PurchaseDTO;
import com.example.travelapp.DTO.PurchaseResponse;

public interface CheckoutService {
    PurchaseResponse placeOrder(PurchaseDTO purchase);
}
