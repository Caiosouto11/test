package com.sistemafinanceiro.controller;

import com.sistemafinanceiro.services.PessoaServices;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import com.sistemafinanceiro.dto.PessoaDTO;
import com.sistemafinanceiro.services.PessoaServices.Mensagem;

@RestController
@RequestMapping("/pessoas")
@SecurityRequirement(name = "bearer-key")
@RequiredArgsConstructor
public class PessoaController {

    private final PessoaServices pessoaServices;

    @PostMapping
    public ResponseEntity<PessoaDTO> salvar(@RequestBody PessoaDTO dto) {
        PessoaDTO pessoaSalva = pessoaServices.salvar(dto);
        URI location = URI.create("/pessoas/" + pessoaSalva.id()); // gera a URI
        return ResponseEntity.created(location).body(pessoaSalva); // retorna 201
    }


    /*@GetMapping
    public ResponseEntity<List<PessoaDTO>> listar() {
        return ResponseEntity.ok(pessoaServices.listarTodas());
    }*/

    @GetMapping
    public ResponseEntity<Page<PessoaDTO>> listar(
            @PageableDefault(size = 50, sort = "id") Pageable paginacao
    ) {
        Page<PessoaDTO> pessoas = pessoaServices.listarTodas(paginacao);
        return ResponseEntity.ok(pessoas);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PessoaDTO> buscarPorId(@PathVariable Long id) {
        PessoaDTO pessoa = pessoaServices.buscarPorId(id);
        return pessoa != null ? ResponseEntity.ok(pessoa) : ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<PessoaDTO> atualizar(@PathVariable Long id, @RequestBody PessoaDTO dto) {
        PessoaDTO atualizada = pessoaServices.atualizar(id, dto);
        return atualizada != null ? ResponseEntity.ok(atualizada) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        pessoaServices.excluir(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/desativar")
    public ResponseEntity<Void> desativar(@PathVariable Long id) {
        pessoaServices.desativar(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/reativar")
    public ResponseEntity<Void> reativar(@PathVariable Long id) {
        pessoaServices.reativarPessoa(id);
        return ResponseEntity.noContent().build();
    }
}
