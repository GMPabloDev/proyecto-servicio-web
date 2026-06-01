package com.evaluacion1.demo.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateEmpresaRequest(
        @NotBlank(message = "El nombre de la empresa es obligatorio")
        String nombre,

        @NotBlank(message = "La descripción es obligatoria")
        String descripcion,

        String ubicacion) {
}
