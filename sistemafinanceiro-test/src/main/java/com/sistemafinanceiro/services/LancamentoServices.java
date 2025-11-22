package com.sistemafinanceiro.services;

import com.sistemafinanceiro.dto.LancamentoDTO;
import com.sistemafinanceiro.entity.Categoria;
import com.sistemafinanceiro.entity.Lancamento;
import com.sistemafinanceiro.entity.Pessoa;
import com.sistemafinanceiro.repository.CategoriaRepository;
import com.sistemafinanceiro.repository.LancamentoRepository;
import com.sistemafinanceiro.repository.PessoaRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LancamentoServices {

    private final LancamentoRepository lancamentoRepository;
    private final PessoaRepository pessoaRepository;
    private final CategoriaRepository categoriaRepository;

    public LancamentoDTO salvar(LancamentoDTO dto) {
        Lancamento lancamento = toEntity(dto);
        return toDTO(lancamentoRepository.save(lancamento));
    }

    public List<LancamentoDTO> listarTodos() {
        return lancamentoRepository.findAll().stream()
                .map(this::toDTO)
                .toList();
    }

    public LancamentoDTO buscarPorId(Long id) {
        Lancamento lancamento = lancamentoRepository.findById(id)
                .orElseThrow();
        return toDTO(lancamento);
    }

    public LancamentoDTO atualizar(Long id, LancamentoDTO dto) {
        Lancamento existente = lancamentoRepository.findById(id)
                .orElseThrow();

        Pessoa pessoa = pessoaRepository.findById(dto.pessoaId())
                .orElseThrow();
        Categoria categoria = categoriaRepository.findById(dto.categoriaId())
                .orElseThrow();

        existente.setDescricao(dto.descricao());
        existente.setDataVencimento(dto.dataVencimento());
        existente.setDataPagamento(dto.dataPagamento());
        existente.setValor(dto.valor());
        existente.setObservacao(dto.observacao());
        existente.setTipo(dto.tipo());
        existente.setPessoa(pessoa);
        existente.setCategoria(categoria);

        return toDTO(lancamentoRepository.save(existente));
    }

    public void excluir(Long id) {
        Lancamento existente = lancamentoRepository.findById(id)
                .orElseThrow();
        lancamentoRepository.delete(existente);
    }

    // conversão

    private LancamentoDTO toDTO(Lancamento lancamento) {
        return new LancamentoDTO(
                lancamento.getId(),
                lancamento.getDescricao(),
                lancamento.getDataVencimento(),
                lancamento.getDataPagamento(),
                lancamento.getValor(),
                lancamento.getObservacao(),
                lancamento.getTipo(),
                lancamento.getCategoria().getId(),
                lancamento.getPessoa().getId()
        );
    }

    private Lancamento toEntity(LancamentoDTO dto) {
        Pessoa pessoa = pessoaRepository.findById(dto.pessoaId())
                .orElseThrow();
        Categoria categoria = categoriaRepository.findById(dto.categoriaId())
                .orElseThrow();

        return new Lancamento(
                dto.id(),
                dto.descricao(),
                dto.dataVencimento(),
                dto.dataPagamento(),
                dto.valor(),
                dto.observacao(),
                dto.tipo(),
                categoria,
                pessoa
        );
    }
}
