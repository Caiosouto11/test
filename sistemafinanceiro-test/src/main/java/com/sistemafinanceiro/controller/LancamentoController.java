package com.sistemafinanceiro.controller;

import com.sistemafinanceiro.dto.LancamentoDTO;
import com.sistemafinanceiro.services.LancamentoServices;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/lancamentos")
@SecurityRequirement(name = "bearer-key")
@RequiredArgsConstructor
public class LancamentoController {

    private final LancamentoServices lancamentoServices;

    @PostMapping
    public ResponseEntity <LancamentoDTO> salvar(@RequestBody @Valid LancamentoDTO dto) {
        return ResponseEntity.ok(lancamentoServices.salvar(dto));
    }

    @GetMapping
    public ResponseEntity<List<LancamentoDTO>> listarTodos() {
        return ResponseEntity.ok(lancamentoServices.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LancamentoDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(lancamentoServices.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<LancamentoDTO> atualizar(@PathVariable Long id, @RequestBody @Valid LancamentoDTO dto) {
        return ResponseEntity.ok(lancamentoServices.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        lancamentoServices.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
