package com.postech.techchallenge.application.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.postech.techchallenge.application.dto.request.ItemDoCardapioRequest;
import com.postech.techchallenge.application.dto.response.ItemDoCardapioResponse;
import com.postech.techchallenge.application.mapper.ItemDoCardapioMapper;
import com.postech.techchallenge.application.service.ItemDoCardapioService;
import com.postech.techchallenge.domain.repository.ItemDoCardapioRepository;
import com.postech.techchallenge.domain.exception.ItemDoCardapioNaoEncontradoException;

@Service
public class ItemDoCardapioServiceImpl implements ItemDoCardapioService {

    private final ItemDoCardapioRepository repository;

    public ItemDoCardapioServiceImpl(ItemDoCardapioRepository repository) {
        this.repository = repository;
    }

    @Override
    public ItemDoCardapioResponse criar(ItemDoCardapioRequest request) {
        var entity = ItemDoCardapioMapper.toEntity(request);
        var salvo = repository.save(entity);
        return ItemDoCardapioMapper.toResponse(salvo);
    }

    @Override
    public ItemDoCardapioResponse buscarPorId(Long id) {
        var usuario = repository.findById(id)
                .orElseThrow(() -> new ItemDoCardapioNaoEncontradoException(id));

        return ItemDoCardapioMapper.toResponse(usuario);
    }

    @Override
    public List<ItemDoCardapioResponse> listarTodos() {
        return repository.findAll()
                .stream()
                .map(ItemDoCardapioMapper::toResponse)
                .toList();
    }

    @Override
    public void deletar(Long id) {
        if (!repository.existsById(id)) {
            throw new ItemDoCardapioNaoEncontradoException(id);
        }
        repository.deleteById(id);
    }

    @Override
    public ItemDoCardapioResponse atualizar(Long id, ItemDoCardapioRequest request) {
        var restauranteExistente = repository.findById(id)
                .orElseThrow(() -> new ItemDoCardapioNaoEncontradoException(id));

        restauranteExistente.setNome(request.getNome());
        restauranteExistente.setDescricao(request.getDescricao());
        restauranteExistente.setPreco(request.getPreco());
        restauranteExistente.setDisponivel(request.isDisponivel());
        restauranteExistente.setFotoUrl(request.getFotoUrl());

        var atualizado = repository.save(restauranteExistente);
        return ItemDoCardapioMapper.toResponse(atualizado);
    }
}
