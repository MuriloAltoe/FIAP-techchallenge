package com.postech.techchallenge.application.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ItemDoCardapioRequest {
    private Long id;
    private String nome;
    private String descricao;
    private Double preco;
    private boolean disponivel;
    private String fotoUrl;
}
