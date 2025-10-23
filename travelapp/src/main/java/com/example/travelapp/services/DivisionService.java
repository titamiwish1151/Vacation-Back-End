package com.example.travelapp.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.travelapp.DTO.DivisionDTO;
import com.example.travelapp.dao.DivisionRepository;
import com.example.travelapp.mapper.DivisionMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DivisionService {

    private final DivisionRepository divisionRepository;
    private final DivisionMapper divisionMapper;

    public List<DivisionDTO> getAllDivisions() {
        return divisionRepository.findAll()
                .stream()
                .map(divisionMapper::toDTO)
                .collect(Collectors.toList());
    }

    public List<DivisionDTO> getDivisionsByCountryId(Long countryId) {
        return divisionRepository.findByCountryId(countryId)
                .stream()
                .map(divisionMapper::toDTO)
                .collect(Collectors.toList());
    }
}


