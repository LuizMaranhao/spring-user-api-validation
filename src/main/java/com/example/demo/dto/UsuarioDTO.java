package com.example.demo.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Record para transporte de dados com validações integradas.
 * O uso de record garante imutabilidade, ideal para DTOs.
 */
public record UsuarioDTO(
        @NotBlank(message = "O nome não pode ser vazio")
        @Size(min = 3, message = "O nome deve ter no mínimo 3 caracteres")
        String nome,

        @Min(value = 1, message = "A idade deve ser um valor positivo")
        Integer idade
) {}
