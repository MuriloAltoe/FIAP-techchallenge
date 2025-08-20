package com.postech.techchallenge.application.mapper;

import com.postech.techchallenge.application.dto.request.ItemDoCardapioRequest;
import com.postech.techchallenge.application.dto.response.ItemDoCardapioResponse;

import com.postech.techchallenge.domain.entities.ItemDoCardapio;

public class ItemDoCardapioMapper {

    public static ItemDoCardapio toEntity(ItemDoCardapioRequest dto) {
        return new ItemDoCardapio(null,
                dto.getNome(),
                dto.getDescricao(),
                dto.getPreco(),
                dto.isDisponivel(),
                dto.getFotoUrl());
    }

    public static ItemDoCardapioResponse toResponse(ItemDoCardapio usuario) {
        return new ItemDoCardapioResponse(
                usuario.getNome(),
                usuario.getDescricao(),
                usuario.getPreco(),
                usuario.isDisponivel(),
                usuario.getFotoUrl());
    }
}
