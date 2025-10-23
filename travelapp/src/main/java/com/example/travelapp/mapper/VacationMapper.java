package com.example.travelapp.mapper;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.travelapp.DTO.ExcursionDTO;
import com.example.travelapp.DTO.VacationDTO;
import com.example.travelapp.entities.Excursion;
import com.example.travelapp.entities.Vacation;

@Component
public class VacationMapper {
	@Autowired
	private ExcursionMapper excursionMapper;

	public VacationDTO toDTO(Vacation vacation) {
		if (vacation == null)
			return null;

		List<ExcursionDTO> excursionDTOs = vacation.getExcursions().stream().map(excursionMapper::toDTO)
				.collect(Collectors.toList());

		return VacationDTO.builder().id(vacation.getId())
				.vacation_title(vacation.getVacationTitle())
				.description(vacation.getDescription())
				.travel_price(vacation.getTravelFarePrice())
				.image_URL(vacation.getImageURL())
				.excursions(excursionDTOs).build();
	}

	public Vacation toEntity(VacationDTO dto) {
		if (dto == null)
			return null;

		List<Excursion> excursions = dto.getExcursions().stream().map(excursionMapper::toEntity)
				.collect(Collectors.toList());

		Vacation vacation = new Vacation();
		vacation.setId(dto.getId());
		vacation.setVacationTitle(dto.getVacation_title());
		vacation.setDescription(dto.getDescription());
		vacation.setTravelFarePrice(dto.getTravel_price());
		vacation.setImageURL(dto.getImage_URL());
		vacation.setExcursions(excursions);

		return vacation;
	}
}
