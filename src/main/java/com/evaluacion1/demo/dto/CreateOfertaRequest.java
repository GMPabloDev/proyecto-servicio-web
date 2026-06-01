package com.evaluacion1.demo.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateOfertaRequest(
        @NotBlank(message = "El título es obligatorio")
        String titulo,

        @NotBlank(message = "La descripción es obligatoria")
        String descripcion,

        String ubicacion,
        String salario,
        String tipo,

        Long empresaId) {
}
