package com.example.travelapp.DTO;

import org.springframework.hateoas.server.core.Relation;

import lombok.*;

import jakarta.validation.constraints.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Relation(collectionRelation = "customers")
public class CustomerDTO {

	private Long id;

	@NotBlank(message = "First name is required")
	private String firstName;

	@NotBlank(message = "Last name is required")
	private String lastName;

	@NotBlank(message = "Address is required")
	private String address;

	@NotBlank(message = "Postal code is required")
	private String postal_code;

	@NotBlank(message = "Phone is required")
	private String phone;

	@NotNull(message = "Division ID is required")
	private Long divisionId;
}
