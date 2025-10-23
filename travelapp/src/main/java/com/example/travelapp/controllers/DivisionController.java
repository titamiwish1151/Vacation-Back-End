package com.example.travelapp.controllers;

import java.util.List;

import org.springframework.hateoas.CollectionModel;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.travelapp.DTO.DivisionDTO;
import com.example.travelapp.services.DivisionService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/divisions")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class DivisionController {

    private final DivisionService divisionService;

    @GetMapping
    public CollectionModel<DivisionDTO> getAllDivisions() {
        List<DivisionDTO> dtos = divisionService.getAllDivisions();
        return CollectionModel.of(dtos);
    }

    @GetMapping("/country/{countryId}")
    public CollectionModel<DivisionDTO> getDivisionsByCountryId(@PathVariable Long countryId) {
        List<DivisionDTO> dtos = divisionService.getDivisionsByCountryId(countryId);
        return CollectionModel.of(dtos);
    }
}



