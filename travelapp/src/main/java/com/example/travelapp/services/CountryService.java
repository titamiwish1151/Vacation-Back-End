package com.example.travelapp.services;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.travelapp.DTO.CountryDTO;
import com.example.travelapp.dao.CountryRepository;
import com.example.travelapp.entities.Country;
import com.example.travelapp.mapper.CountryMapper;

@Service
public class CountryService {

	@Autowired
	private CountryRepository countryRepository;

	@Autowired
	private CountryMapper countryMapper;

	public List<CountryDTO> getAllCountries() {
		return countryRepository.findAll().stream().map(countryMapper::toDTO).collect(Collectors.toList());
	}

	public CountryDTO getCountryById(Long id) {
		Optional<Country> countryOpt = countryRepository.findById(id);
		return countryOpt.map(countryMapper::toDTO).orElse(null);
	}

}
