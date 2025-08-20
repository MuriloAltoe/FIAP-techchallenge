package com.postech.techchallenge.application.mapper;

import com.postech.techchallenge.application.dto.request.TipoUsuarioRequest;
import com.postech.techchallenge.application.dto.response.TipoUsuarioResponse;
import com.postech.techchallenge.domain.entities.TipoUsuario;

public class TipoUsuarioMapper {

    public static TipoUsuario toEntity(TipoUsuarioRequest dto) {
        return new TipoUsuario(dto.getId(), dto.getNome());
    }

    public static TipoUsuarioResponse toResponse(TipoUsuario tipoUsuario) {
        return new TipoUsuarioResponse(tipoUsuario.getNome());
    }
}


