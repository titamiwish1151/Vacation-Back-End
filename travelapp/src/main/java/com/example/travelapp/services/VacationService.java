package com.example.travelapp.services;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.hateoas.EntityModel;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;

import com.example.travelapp.DTO.ExcursionDTO;
import com.example.travelapp.DTO.VacationDTO;
import com.example.travelapp.controllers.VacationController;
import com.example.travelapp.dao.ExcursionRepository;
import com.example.travelapp.dao.VacationRepository;
import com.example.travelapp.entities.Vacation;

@Service
public class VacationService {

	@Autowired
	private VacationRepository vacationRepository;

	@Autowired
	private ExcursionRepository excursionRepository;

	public List<EntityModel<VacationDTO>> getAllVacations() {
		List<Vacation> vacations = vacationRepository.findAll();
		return vacations.stream().map(vacation -> {
			List<ExcursionDTO> excursions = excursionRepository
					.findByVacationId(vacation.getId()).stream().map(excursion -> new ExcursionDTO(excursion.getId(),
							excursion.getExcursion_title(), excursion.getExcursion_price(), excursion.getImage_URL()))
					.collect(Collectors.toList());

			VacationDTO vacationDTO = new VacationDTO(vacation.getId(), vacation.getVacationTitle(),
					vacation.getDescription(), vacation.getTravelFarePrice(), vacation.getImageURL(), excursions);

			return EntityModel.of(vacationDTO,
					linkTo(methodOn(VacationController.class).getVacationById(vacation.getId())).withSelfRel());
		}).collect(Collectors.toList());
	}

	public EntityModel<VacationDTO> getVacationById(Long id) {
		Optional<Vacation> vacationOptional = vacationRepository.findById(id);
		if (vacationOptional.isPresent()) {
			Vacation vacation = vacationOptional.get();

			VacationDTO vacationDTO = new VacationDTO(vacation.getId(), vacation.getVacationTitle(),
					vacation.getDescription(), vacation.getTravelFarePrice(), vacation.getImageURL(),
					excursionRepository.findByVacationId(vacation.getId()).stream()
							.map(excursion -> new ExcursionDTO(excursion.getId(), excursion.getExcursion_title(),
									excursion.getExcursion_price(), excursion.getImage_URL()))
							.collect(Collectors.toList()));

			return EntityModel.of(vacationDTO,
					linkTo(methodOn(VacationController.class).getVacationById(id)).withSelfRel());
		}
		return null;
	}

}
