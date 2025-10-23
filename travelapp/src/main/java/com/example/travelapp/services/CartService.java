package com.example.travelapp.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.travelapp.DTO.CartDTO;
import com.example.travelapp.DTO.CartItemDTO;
import com.example.travelapp.dao.CartItemRepository;
import com.example.travelapp.dao.CartRepository;
import com.example.travelapp.entities.CartItem;
import com.example.travelapp.mapper.CartMapper;

@Service
public class CartService {

	@Autowired
	private CartRepository cartRepository;

	@Autowired
	private CartItemRepository cartItemRepository;

	@Autowired
	private CartMapper cartMapper;

	public List<CartDTO> getAllCarts() {
		return cartRepository.findAll().stream().map(cartMapper::toDTO).collect(Collectors.toList());
	}

	public List<CartItemDTO> getCartItemsByCartId(Long cartId) {
		List<CartItem> cartItems = cartItemRepository.findByCartId(cartId);
		return cartItems.stream().map(cartMapper::toCartItemDTO).collect(Collectors.toList());
	}
}
