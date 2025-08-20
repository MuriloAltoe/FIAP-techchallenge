package com.postech.techchallenge.application.service;

import java.util.List;

import com.postech.techchallenge.application.dto.request.RestauranteRequest;
import com.postech.techchallenge.application.dto.response.RestauranteResponse;

public interface RestauranteService {
    RestauranteResponse criar(RestauranteRequest request);
    RestauranteResponse buscarPorId(Long id);
    List<RestauranteResponse> listarTodos();
    RestauranteResponse atualizar(Long id, RestauranteRequest request);
    void deletar(Long id);
}
