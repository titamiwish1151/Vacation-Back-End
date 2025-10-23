package com.example.travelapp.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.CrossOrigin;

import com.example.travelapp.entities.Division;

@CrossOrigin(origins = "*")
@Repository
public interface DivisionRepository extends JpaRepository<Division, Long> {
	List<Division> findByCountryId(Long countryId);
}
