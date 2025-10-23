package com.example.travelapp.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.CrossOrigin;

import com.example.travelapp.entities.Excursion;

@CrossOrigin(origins = "*")
@Repository
public interface ExcursionRepository extends JpaRepository<Excursion, Long> {
	List<Excursion> findByVacationId(Long vacationId);
	Optional<Excursion> findByIdAndVacationId(Long excursionId, Long vacationId);
}
