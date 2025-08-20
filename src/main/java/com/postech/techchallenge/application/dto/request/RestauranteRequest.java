package com.postech.techchallenge.application.dto.request;

import java.time.LocalTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RestauranteRequest {
    private Long id;
    private String nome;
    private String endereco;
    private String tipoDeCozinha;
    private LocalTime horarioAbertura;
    private LocalTime horarioFechamento;
}