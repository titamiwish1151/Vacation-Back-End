package com.example.travelapp.mapper;

import org.springframework.stereotype.Component;

import com.example.travelapp.DTO.CountryDTO;
import com.example.travelapp.entities.Country;

@Component
public class CountryMapper {

	public CountryDTO toDTO(Country country) {
		if (country == null)
			return null;
		return CountryDTO.builder().id(country.getId()).country_name(country.getCountryName()).build();
	}
}
