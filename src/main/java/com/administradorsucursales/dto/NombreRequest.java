package com.administradorsucursales.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class NombreRequest {
    @NotBlank(message = "El nombre no puede estar vacio")
    private String nombre;
}
