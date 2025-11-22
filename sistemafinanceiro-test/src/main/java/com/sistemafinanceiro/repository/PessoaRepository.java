package com.sistemafinanceiro.repository;

import com.sistemafinanceiro.entity.Pessoa;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PessoaRepository extends JpaRepository<Pessoa, Long> {

    Page<Pessoa> findByAtivoTrue(Pageable pageable);

}
