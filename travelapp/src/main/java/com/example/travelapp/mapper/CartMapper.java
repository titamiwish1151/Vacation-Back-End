package com.example.travelapp.mapper;

import com.example.travelapp.DTO.*;
import com.example.travelapp.entities.*;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class CartMapper {

	public CartDTO toDTO(Cart cart) {
		if (cart == null)
			return null;

		return CartDTO.builder()
				.id(cart.getId())
				.packagePrice(cart.getPackagePrice())
				.partySize(cart.getPartySize())
				.status(cart.getStatus().name())
				.customer(toCustomerDTO(cart.getCustomer()))
				.build();
	}

	public CartItemDTO toCartItemDTO(CartItem cartItem) {
		if (cartItem == null)
			return null;

		Vacation vacation = cartItem.getVacation();
		List<ExcursionDTO> excursions = cartItem
				.getExcursions().stream().map(excursion -> new ExcursionDTO(excursion.getId(),
						excursion.getExcursion_title()
						, excursion.getExcursion_price()
						, excursion.getImage_URL()))
				.collect(Collectors.toList());

		VacationDTO vacationDTO = new VacationDTO(vacation.getId()
				, vacation.getVacationTitle()
				,vacation.getDescription()
				, vacation.getTravelFarePrice()
				, vacation.getImageURL()
				, excursions);

		return CartItemDTO.builder().vacation(vacationDTO).excursions(excursions).build();
	}

	private CustomerDTO toCustomerDTO(Customer customer) {
		if (customer == null)
			return null;
		return CustomerDTO.builder()
				.id(customer.getId())
				.firstName(customer.getFirstName())
				.lastName(customer.getLastName())
				.address(customer.getAddress())
				.postal_code(customer.getPostalCode())
				.phone(customer.getPhone())
				.build();
	}
}
