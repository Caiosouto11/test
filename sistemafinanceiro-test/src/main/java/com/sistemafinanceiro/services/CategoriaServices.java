package com.sistemafinanceiro.services;

import com.sistemafinanceiro.dto.CategoriaDTO;
import com.sistemafinanceiro.entity.Categoria;
import com.sistemafinanceiro.repository.CategoriaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoriaServices {

    private final CategoriaRepository categoriaRepository;


    public CategoriaDTO salvar(CategoriaDTO dto) {
        Categoria categoria = toEntity(dto);
        Categoria categoriaSalva = categoriaRepository.save(categoria);
        return toDTO(categoriaSalva);
    }


    public List<CategoriaDTO> listarTodas() {
        return categoriaRepository.findAll().stream()
                .map(this::toDTO)
                .toList();
    }


    public CategoriaDTO buscarPorId(Long id) {
        Categoria categoria = categoriaRepository.findById(id).orElse(null);
        return categoria != null ? toDTO(categoria) : null;
    }


    public CategoriaDTO atualizar(Long id, CategoriaDTO dto) {
        Categoria existente = categoriaRepository.findById(id).orElse(null);
        if (existente != null) {
            existente.setNome(dto.nome());
            Categoria categoriaAtualizada = categoriaRepository.save(existente);
            return toDTO(categoriaAtualizada);
        }
        return null;
    }


    public void excluir(Long id) {
        Categoria existente = categoriaRepository.findById(id).orElse(null);
        if (existente != null) {
            categoriaRepository.delete(existente);
        }
    }

    // Conversões

    private CategoriaDTO toDTO(Categoria categoria) {
        return new CategoriaDTO(
                categoria.getId(),
                categoria.getNome()
        );
    }

    private Categoria toEntity(CategoriaDTO dto) {
        return new Categoria(
                dto.id(),
                dto.nome()

        );
    }
}
