package com.example.travelapp.mapper;

import org.springframework.stereotype.Component;

import com.example.travelapp.DTO.DivisionDTO;
import com.example.travelapp.entities.Division;

@Component
public class DivisionMapper {
    public DivisionDTO toDTO(Division division) {
        return DivisionDTO.builder()
                .id(division.getId())
                .division_name(division.getDivisionName())
                .country_id(division.getCountry().getId())
                .build();
    }
}
