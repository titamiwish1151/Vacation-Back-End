package com.example.travelapp.DTO;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.hateoas.server.core.Relation;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Relation(collectionRelation = "vacations")
public class VacationDTO {

	private Long id;
	private String vacation_title;
	private String description;
	private BigDecimal travel_price;
	private String image_URL;
	private List<ExcursionDTO> excursions;

}
