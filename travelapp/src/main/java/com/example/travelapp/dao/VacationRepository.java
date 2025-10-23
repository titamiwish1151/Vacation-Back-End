package com.example.travelapp.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.CrossOrigin;

import com.example.travelapp.entities.Vacation;

@CrossOrigin(origins = "*")
@Repository
public interface VacationRepository extends JpaRepository<Vacation, Long> {
	List<Vacation> findAll();
	
	Optional<Vacation> findById(Long id);
}
