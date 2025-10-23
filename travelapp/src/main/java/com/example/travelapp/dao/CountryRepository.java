package com.example.travelapp.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.CrossOrigin;

import com.example.travelapp.entities.Country;

@CrossOrigin(origins = "*")
@Repository
public interface CountryRepository extends JpaRepository<Country, Long> {
}
