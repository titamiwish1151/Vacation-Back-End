package com.example.travelapp.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.travelapp.DTO.CartDTO;
import com.example.travelapp.DTO.CartItemDTO;
import com.example.travelapp.services.CartService;

@RestController
@RequestMapping("/api/carts")
@CrossOrigin(origins = "*")
public class CartController {

	@Autowired
	private CartService cartService;

	@GetMapping
	public List<CartDTO> getAllCarts() {
		return cartService.getAllCarts();
	}

	@GetMapping("/{cartId}/cartItems")
	public List<CartItemDTO> getCartItems(@PathVariable Long cartId) {
		return cartService.getCartItemsByCartId(cartId);
	}
}
