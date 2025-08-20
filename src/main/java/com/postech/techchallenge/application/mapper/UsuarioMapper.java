package com.postech.techchallenge.application.mapper;

import com.postech.techchallenge.application.dto.request.UsuarioRequest;
import com.postech.techchallenge.application.dto.response.UsuarioResponse;
import com.postech.techchallenge.domain.entities.TipoUsuario;
import com.postech.techchallenge.domain.entities.Usuario;

public class UsuarioMapper {

    public static Usuario toEntity(UsuarioRequest dto) {
        TipoUsuario tipoUsuario = new TipoUsuario(dto.getTipoUsuarioId()); // apenas o id

        return new Usuario(null,
                dto.getNome(),
                dto.getEmail(),
                dto.getUserLogin(),
                dto.getSenha(),
                dto.getUltimaAlteracao(),
                tipoUsuario);
    }

    public static UsuarioResponse toResponse(Usuario usuario) {
        return new UsuarioResponse(
                usuario.getNome(),
                usuario.getEmail(),
                usuario.getUserLogin(),
                usuario.getSenha(),
                usuario.getUltimaAlteracao(),
                usuario.getTipoUsuario().getId());
    }
}
