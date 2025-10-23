package com.example.travelapp.DTO;

import java.math.BigDecimal;

import org.springframework.hateoas.server.core.Relation;

import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Relation(collectionRelation = "carts")
public class CartDTO {

    private Long id;

    @NotNull(message = "Package price is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Package price must be positive")
    private BigDecimal packagePrice;

    @Min(value = 1, message = "Party size must be at least 1")
    private int partySize;

    @NotBlank(message = "Status is required")
    private String status;

    @NotNull(message = "Customer information is required")
    @Valid
    private CustomerDTO customer;
}

