package com.postech.techchallenge.application.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.postech.techchallenge.application.dto.request.RestauranteRequest;
import com.postech.techchallenge.application.dto.response.RestauranteResponse;
import com.postech.techchallenge.application.mapper.RestauranteMapper;
import com.postech.techchallenge.application.service.RestauranteService;
import com.postech.techchallenge.domain.repository.RestauranteRepository;
import com.postech.techchallenge.domain.exception.RestauranteNaoEncontradoException;

@Service
public class RestauranteServiceImpl implements RestauranteService {

    private final RestauranteRepository repository;

    public RestauranteServiceImpl(RestauranteRepository repository) {
        this.repository = repository;
    }

    @Override
    public RestauranteResponse criar(RestauranteRequest request) {
        var entity = RestauranteMapper.toEntity(request);
        var salvo = repository.save(entity);
        return RestauranteMapper.toResponse(salvo);
    }

    @Override
    public RestauranteResponse buscarPorId(Long id) {
        var usuario = repository.findById(id)
                .orElseThrow(() -> new RestauranteNaoEncontradoException(id));

        return RestauranteMapper.toResponse(usuario);
    }

    @Override
    public List<RestauranteResponse> listarTodos() {
        return repository.findAll()
                .stream()
                .map(RestauranteMapper::toResponse)
                .toList();
    }

    @Override
    public void deletar(Long id) {
        if (!repository.existsById(id)) {
            throw new RestauranteNaoEncontradoException(id);
        }
        repository.deleteById(id);
    }

    @Override
    public RestauranteResponse atualizar(Long id, RestauranteRequest request) {
        var restauranteExistente = repository.findById(id)
                .orElseThrow(() -> new RestauranteNaoEncontradoException(id));

        restauranteExistente.setNome(request.getNome());
        restauranteExistente.setEndereco(request.getEndereco());
        restauranteExistente.setTipoDeCozinha(request.getTipoDeCozinha());
        restauranteExistente.setHorarioAbertura(request.getHorarioAbertura());
        restauranteExistente.setHorarioFechamento(request.getHorarioFechamento());

        var atualizado = repository.save(restauranteExistente);
        return RestauranteMapper.toResponse(atualizado);
    }
}
