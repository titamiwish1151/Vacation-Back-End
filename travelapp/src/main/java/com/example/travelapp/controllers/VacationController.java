package com.example.travelapp.controllers;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.travelapp.DTO.VacationDTO;
import com.example.travelapp.services.VacationService;

@RestController
@RequestMapping("/api/vacations")
@CrossOrigin(origins = "*")
public class VacationController {

	@Autowired
	private VacationService vacationService;

	@GetMapping
	public ResponseEntity<CollectionModel<EntityModel<VacationDTO>>> getAllVacations() {
		List<EntityModel<VacationDTO>> vacationModels = vacationService.getAllVacations();
		CollectionModel<EntityModel<VacationDTO>> model = CollectionModel.of(vacationModels);
		model.add(linkTo(methodOn(VacationController.class).getAllVacations()).withSelfRel());
		return ResponseEntity.ok(model);
	}

	@GetMapping("/{id}")
	public ResponseEntity<EntityModel<VacationDTO>> getVacationById(@PathVariable Long id) {
		EntityModel<VacationDTO> vacation = vacationService.getVacationById(id);
		return ResponseEntity.ok(vacation);
	}

}
