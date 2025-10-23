package com.example.travelapp.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.CrossOrigin;

import com.example.travelapp.entities.Cart;

@CrossOrigin(origins = "*")
@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {
}
