package com.sistemafinanceiro.domain.usuario;

import com.sistemafinanceiro.domain.usuario.Usuario;

public record DadosDetalhamentoUsuario(Long id, String login) {
    public DadosDetalhamentoUsuario(Usuario usuario) {
        this(usuario.getId(), usuario.getLogin());
    }
}
