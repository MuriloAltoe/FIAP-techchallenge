package com.postech.techchallenge.application.dto.request;

import java.time.LocalDate;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UsuarioRequest {
    private Long id;
    private String nome;
    private String email;
    private String userLogin;
    private String senha;
    private LocalDate ultimaAlteracao;
    private Long tipoUsuarioId;
}