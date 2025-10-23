package com.example.travelapp.services;

import java.util.List;
import java.util.Set;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.travelapp.DTO.PurchaseDTO;
import com.example.travelapp.DTO.PurchaseResponse;
import com.example.travelapp.dao.CustomerRepository;
import com.example.travelapp.entities.Cart;
import com.example.travelapp.entities.CartItem;
import com.example.travelapp.entities.Customer;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CheckoutServiceImpl implements CheckoutService {

	private final CustomerRepository customerRepository;

	@Override
	@Transactional
	public PurchaseResponse placeOrder(PurchaseDTO purchase) {

		String orderTrackingNumber = UUID.randomUUID().toString();

		Customer customer = purchase.getCustomer();
		Cart cart = purchase.getCart();
		List<CartItem> cartItems = purchase.getCartItems();

		cart.setOrderTrackingNumber(orderTrackingNumber);
		cart.setCustomer(customer);

		for (CartItem item : cartItems) {
			item.setCart(cart);
		}

		cart.setCartItems(cartItems);

		customer.setCarts(Set.of(cart));

		customerRepository.save(customer);

		return new PurchaseResponse(orderTrackingNumber);
	}
}

