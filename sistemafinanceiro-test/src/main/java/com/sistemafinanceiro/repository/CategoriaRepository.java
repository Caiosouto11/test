package com.sistemafinanceiro.repository;

import com.sistemafinanceiro.entity.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}
