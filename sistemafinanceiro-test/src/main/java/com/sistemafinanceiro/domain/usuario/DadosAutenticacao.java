package com.sistemafinanceiro.domain.usuario;

import jakarta.validation.constraints.NotBlank;

public record DadosAutenticacao(String login, String senha) {
        @Override
        public String login() {
                return login;
        }

        @Override
        public String senha() {
                return senha;
        }
}