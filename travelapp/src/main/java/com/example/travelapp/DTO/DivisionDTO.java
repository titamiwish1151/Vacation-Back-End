package com.example.travelapp.DTO;

import org.springframework.hateoas.server.core.Relation;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Relation(collectionRelation = "divisions")
public class DivisionDTO {

	private Long id;
	@NotBlank(message = "Division name is required")
	private String division_name;
	@NotNull(message = "Country ID is required")
	private Long country_id;
}
