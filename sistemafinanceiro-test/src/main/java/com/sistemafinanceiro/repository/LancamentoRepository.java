package com.sistemafinanceiro.repository;

import com.sistemafinanceiro.entity.Lancamento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LancamentoRepository extends JpaRepository<Lancamento, Long> {
}
