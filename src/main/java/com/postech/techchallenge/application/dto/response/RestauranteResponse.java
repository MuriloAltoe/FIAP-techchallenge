package com.postech.techchallenge.application.dto.response;

import java.time.LocalTime;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class RestauranteResponse {
    private String nome;
    private String endereco;
    private String tipoDeCozinha;
    private LocalTime horarioAbertura;
    private LocalTime horarioFechamento;
  }
