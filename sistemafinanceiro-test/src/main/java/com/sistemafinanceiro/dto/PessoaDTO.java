package com.sistemafinanceiro.dto;

import com.sistemafinanceiro.entity.Endereco;

public record PessoaDTO(
        Long id,
        String nome,
        Boolean ativo,
        Endereco endereco
) {}
