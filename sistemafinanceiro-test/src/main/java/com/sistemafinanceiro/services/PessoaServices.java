package com.sistemafinanceiro.services;

import com.sistemafinanceiro.dto.PessoaDTO;
import com.sistemafinanceiro.entity.Pessoa;
import com.sistemafinanceiro.repository.PessoaRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;


   @Service
   @RequiredArgsConstructor
   public class PessoaServices {

       private final PessoaRepository pessoaRepository;

       public PessoaDTO salvar(PessoaDTO dto) {
           Pessoa pessoa = toEntity(dto);
           Pessoa salva = pessoaRepository.save(pessoa);
           return toDTO(salva);
       }


       public PessoaDTO buscarPorId(Long id) {
           Pessoa pessoa = pessoaRepository.findById(id).orElse(null);
           return pessoa != null ? toDTO(pessoa) : null;
       }

       public PessoaDTO atualizar(Long id, PessoaDTO novaPessoa) {
           Pessoa existente = pessoaRepository.findById(id).orElse(null);
           if (existente == null) return null;

           existente.setNome(novaPessoa.nome());
           existente.setAtivo(novaPessoa.ativo());
           existente.setEndereco(novaPessoa.endereco());

           Pessoa atualizada = pessoaRepository.save(existente);
           return toDTO(atualizada);
       }

       public void excluir(Long id) {
           Pessoa existente = pessoaRepository.findById(id).orElse(null);
           if (existente != null) {
               pessoaRepository.delete(existente);
           }
       }

       public void desativar(Long id) {
           Pessoa existente = pessoaRepository.findById(id).orElse(null);
           if (existente != null) {
               existente.setAtivo(false);
               pessoaRepository.save(existente);
           }
       }

       public void reativarPessoa(Long id) {
           Pessoa existente = pessoaRepository.findById(id).orElse(null);
           if (existente != null) {
               existente.setAtivo(true);
               pessoaRepository.save(existente);
           }
       }

       /*public List<PessoaDTO> listarTodas() {
           return pessoaRepository.findByAtivoTrue()
                   .stream()
                   .map(this::toDTO)
                   .toList();
       }*/

       public Page<PessoaDTO> listarTodas(Pageable pageable) {
           return pessoaRepository.findByAtivoTrue(pageable)
                   .map(this::toDTO);
       }

       // Conversões

       public Pessoa toEntity(PessoaDTO dto) {
           Pessoa pessoa = new Pessoa();
           pessoa.setId(dto.id());
           pessoa.setNome(dto.nome());
           pessoa.setAtivo(dto.ativo());
           pessoa.setEndereco(dto.endereco());
           return pessoa;
       }

       public PessoaDTO toDTO(Pessoa pessoa) {
           return new PessoaDTO(
                   pessoa.getId(),
                   pessoa.getNome(),
                   pessoa.getAtivo(),
                   pessoa.getEndereco()
           );
       }




       @Getter
       @Setter
       @AllArgsConstructor
       public static class Mensagem {
           private String mensagem;
           private PessoaDTO pessoa;
       }
   }