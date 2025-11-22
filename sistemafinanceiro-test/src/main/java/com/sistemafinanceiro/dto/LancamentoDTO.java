package com.sistemafinanceiro.dto;

import com.sistemafinanceiro.entity.TipoLancamento;

import java.math.BigDecimal;
import java.time.LocalDate;

public record LancamentoDTO(
        Long id,
        String descricao,
        LocalDate dataVencimento,
        LocalDate dataPagamento,
        BigDecimal valor,
        String observacao,
        TipoLancamento tipo,
        Long categoriaId,
        Long pessoaId
) {}
