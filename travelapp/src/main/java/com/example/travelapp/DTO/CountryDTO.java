package com.example.travelapp.DTO;

import org.springframework.hateoas.server.core.Relation;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Relation(collectionRelation = "countries")
public class CountryDTO {

	private Long id;
	@NotBlank(message = "Country name is required")
	private String country_name;
}
