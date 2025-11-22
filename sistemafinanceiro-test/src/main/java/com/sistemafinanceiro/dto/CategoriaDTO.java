package com.sistemafinanceiro.dto;

import jakarta.validation.constraints.NotNull;

public record CategoriaDTO(
        @NotNull Long id,
        @NotNull String nome
){}

