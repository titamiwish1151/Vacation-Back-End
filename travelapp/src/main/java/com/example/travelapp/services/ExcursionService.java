package com.example.travelapp.services;

import com.example.travelapp.DTO.ExcursionDTO;
import com.example.travelapp.controllers.ExcursionController;
import com.example.travelapp.dao.ExcursionRepository;
import com.example.travelapp.mapper.ExcursionMapper;

import lombok.RequiredArgsConstructor;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;

import org.springframework.data.rest.webmvc.ResourceNotFoundException;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ExcursionService {

    private final ExcursionRepository excursionRepository;
    private final ExcursionMapper excursionMapper;
    
    public CollectionModel<EntityModel<ExcursionDTO>> getExcursionsByVacationId(Long vacationId) {
        List<EntityModel<ExcursionDTO>> excursions = excursionRepository.findByVacationId(vacationId)
                .stream()
                .map(excursionMapper::toDTO)
                .map(dto -> EntityModel.of(dto,
                        linkTo(methodOn(ExcursionController.class).getExcursionById(dto.getId())).withSelfRel()))
                .collect(Collectors.toList());

        return CollectionModel.of(excursions,
                linkTo(methodOn(ExcursionController.class).getExcursionsByVacationId(vacationId)).withSelfRel());
    }

    public ExcursionDTO getExcursionById(Long id) {
        return excursionRepository.findById(id)
                .map(excursionMapper::toDTO)
                .orElseThrow(() -> new ResourceNotFoundException("Excursion not found with id " + id));
    }
}

