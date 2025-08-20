package com.postech.techchallenge.application.service;

import java.util.List;

import com.postech.techchallenge.application.dto.request.UsuarioRequest;
import com.postech.techchallenge.application.dto.response.UsuarioResponse;

public interface UsuarioService {
    UsuarioResponse criar(UsuarioRequest request);
    UsuarioResponse buscarPorId(Long id);
    List<UsuarioResponse> listarTodos();
    UsuarioResponse atualizar(Long id, UsuarioRequest request);
    void deletar(Long id);
    void atualizarSenha(Long id, String novaSenha);
    UsuarioResponse login(String userLogin, String senha);
    void atualizarTipoUsuario(Long id, Long tipoUsuarioId);
}
