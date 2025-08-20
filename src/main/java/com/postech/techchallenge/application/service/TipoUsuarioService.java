package com.postech.techchallenge.application.service;

import java.util.List;

import com.postech.techchallenge.application.dto.request.TipoUsuarioRequest;
import com.postech.techchallenge.application.dto.response.TipoUsuarioResponse;

public interface TipoUsuarioService {
    TipoUsuarioResponse criar(TipoUsuarioRequest request);
    TipoUsuarioResponse buscarPorId(Long id);
    List<TipoUsuarioResponse> listarTodos();
    TipoUsuarioResponse atualizar(Long id, TipoUsuarioRequest request);
    void deletar(Long id);
}
