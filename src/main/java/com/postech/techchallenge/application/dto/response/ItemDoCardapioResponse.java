package com.postech.techchallenge.application.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class ItemDoCardapioResponse {
    private String nome;
    private String descricao;
    private Double preco;
    private boolean disponivel;
    private String fotoUrl;
  }
