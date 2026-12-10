package com.administradorsucursales.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ProductoMaxStockResponse {
    private String producto;
    private String sucursal;
    private int stock;
}
