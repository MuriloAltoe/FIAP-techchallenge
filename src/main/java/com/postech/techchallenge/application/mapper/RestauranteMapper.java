package com.postech.techchallenge.application.mapper;

import com.postech.techchallenge.application.dto.request.RestauranteRequest;
import com.postech.techchallenge.application.dto.response.RestauranteResponse;

import com.postech.techchallenge.domain.entities.Restaurante;

public class RestauranteMapper {

    public static Restaurante toEntity(RestauranteRequest dto) {
        return new Restaurante(null,
                dto.getNome(),
                dto.getEndereco(),
                dto.getTipoDeCozinha(),
                dto.getHorarioAbertura(),
                dto.getHorarioFechamento());
    }

    public static RestauranteResponse toResponse(Restaurante usuario) {
        return new RestauranteResponse(
                usuario.getNome(),
                usuario.getEndereco(),
                usuario.getTipoDeCozinha(),
                usuario.getHorarioAbertura(),
                usuario.getHorarioFechamento());
    }
}
