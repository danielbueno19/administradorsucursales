package com.administradorsucursales.dto;

import jakarta.validation.constraints.Min;
import lombok.Data;

@Data
public class StockRequest {
    @Min(value = 0, message = "El stock no puede ser negativo")
    private int stock;
}
