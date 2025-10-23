package com.example.travelapp.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.travelapp.DTO.CustomerDTO;
import com.example.travelapp.dao.CustomerRepository;
import com.example.travelapp.dao.DivisionRepository;
import com.example.travelapp.entities.Customer;
import com.example.travelapp.entities.Division;
import com.example.travelapp.mapper.CustomerMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;
    private final DivisionRepository divisionRepository;

    public List<CustomerDTO> getAllCustomers() {
        return customerRepository.findAll()
                .stream().map(customerMapper::toDTO)
                .collect(Collectors.toList());
    }

    public CustomerDTO saveCustomer(CustomerDTO dto) {
        Customer entity = customerMapper.toEntity(dto);
        Division division = divisionRepository.findById(dto.getId()).orElseThrow();
        entity.setDivision(division);
        Customer saved = customerRepository.save(entity);
        return customerMapper.toDTO(saved);
    }
}

