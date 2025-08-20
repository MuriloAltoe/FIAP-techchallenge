package com.postech.techchallenge.application.service;

import java.util.List;

import com.postech.techchallenge.application.dto.request.ItemDoCardapioRequest;
import com.postech.techchallenge.application.dto.response.ItemDoCardapioResponse;

public interface ItemDoCardapioService {
    ItemDoCardapioResponse criar(ItemDoCardapioRequest request);
    ItemDoCardapioResponse buscarPorId(Long id);
    List<ItemDoCardapioResponse> listarTodos();
    ItemDoCardapioResponse atualizar(Long id, ItemDoCardapioRequest request);
    void deletar(Long id);
}
