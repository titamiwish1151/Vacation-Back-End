package com.example.travelapp.mapper;

import org.springframework.stereotype.Component;

import com.example.travelapp.DTO.CustomerDTO;
import com.example.travelapp.entities.Customer;

@Component
public class CustomerMapper {

    public CustomerDTO toDTO(Customer entity) {
        return CustomerDTO.builder()
                .id(entity.getId())
                .firstName(entity.getFirstName())
                .lastName(entity.getLastName())
                .address(entity.getAddress())
                .postal_code(entity.getPostalCode())
                .phone(entity.getPhone())
                .divisionId(entity.getDivision().getId())
                .build();
    }

    public Customer toEntity(CustomerDTO dto) {
        return Customer.builder()
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .address(dto.getAddress())
                .postalCode(dto.getPostal_code())
                .phone(dto.getPhone())
                .build();
    }
}

