package com.postech.techchallenge.application.dto.response;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class UsuarioResponse {
    private String nome;
    private String email;
    private String userLogin;
    private String senha;
    private LocalDate ultimaAlteracao;
    private Long tipoUsuarioId;
  }
