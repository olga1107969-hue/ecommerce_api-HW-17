package com.example.ecommerce_api.dto;

import com.example.ecommerce_api.validation.CreateValidation;
import com.example.ecommerce_api.validation.UpdateValidation;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class ProductRequest {
    @NotBlank(groups = CreateValidation.class)
    private String name;

    @NotNull(groups = CreateValidation.class)
    private Double price;

    private Integer stockQuantity;
    private String description;
}
