package com.example.travelapp.DTO;

import java.math.BigDecimal;

import org.springframework.hateoas.server.core.Relation;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Relation(collectionRelation = "excursions")
public class ExcursionDTO {

	private Long id;

	@NotBlank(message = "Excursion title is required")
	@JsonProperty("excursion_title")
	private String excursionTitle;

	@NotNull(message = "Excursion price is required")
	@DecimalMin(value = "0.0", inclusive = false, message = "Excursion price must be positive")
	@JsonProperty("excursion_price")
	private BigDecimal excursionPrice;

	@NotBlank(message = "Image URL is required")
	@JsonProperty("image_URL")
	private String imageURL;
}
