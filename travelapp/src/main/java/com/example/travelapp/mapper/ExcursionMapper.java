package com.example.travelapp.mapper;

import org.springframework.stereotype.Component;

import com.example.travelapp.DTO.ExcursionDTO;
import com.example.travelapp.entities.Excursion;

@Component
public class ExcursionMapper {

    public ExcursionDTO toDTO(Excursion excursion) {
        ExcursionDTO dto = new ExcursionDTO();
        dto.setId(excursion.getId());
        dto.setExcursionTitle(excursion.getExcursion_title());
        dto.setExcursionPrice(excursion.getExcursion_price());
        dto.setImageURL(excursion.getImage_URL());      
        return dto;
    }

    public Excursion toEntity(ExcursionDTO dto) {
        Excursion excursion = new Excursion();
        excursion.setId(dto.getId());
        excursion.setExcursion_title(dto.getExcursionTitle());
        excursion.setExcursion_price(dto.getExcursionPrice());
        excursion.setImage_URL(dto.getImageURL());
        return excursion;
    }
}
