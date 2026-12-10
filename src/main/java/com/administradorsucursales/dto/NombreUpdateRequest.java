package com.administradorsucursales.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class NombreUpdateRequest {
    @NotBlank(message = "El nombre actual no puede estar vacio")
    private String nombreActual;

    @NotBlank(message = "El nuevo nomre no puede estar vacio")
    private String nuevoNombre;
}
