package com.example.ecommerce_api.dto;

import com.example.ecommerce_api.validation.ValidDateRange;
import lombok.Data;
import java.time.LocalDate;

@Data
@ValidDateRange
public class OrderRequest {
    private LocalDate startDate;
    private LocalDate endDate;
}
