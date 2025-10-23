package com.example.travelapp.controllers;

import com.example.travelapp.DTO.ExcursionDTO;
import com.example.travelapp.services.ExcursionService;

import lombok.RequiredArgsConstructor;

import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.web.bind.annotation.*;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class ExcursionController {

	private final ExcursionService excursionService;
    
    @GetMapping("/vacations/{vacationId}/excursions")
    public CollectionModel<EntityModel<ExcursionDTO>> getExcursionsByVacationId(@PathVariable Long vacationId) {
        return excursionService.getExcursionsByVacationId(vacationId);
    }
    
    @GetMapping("/excursions/{excursionId}")
    public EntityModel<ExcursionDTO> getExcursionById(@PathVariable Long excursionId) {
        ExcursionDTO dto = excursionService.getExcursionById(excursionId);

        return EntityModel.of(
            dto,
            linkTo(methodOn(ExcursionController.class)
                .getExcursionById(excursionId))
            .withSelfRel()
        );
    }

}


