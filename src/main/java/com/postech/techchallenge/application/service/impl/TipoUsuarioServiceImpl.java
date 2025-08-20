package com.postech.techchallenge.application.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.postech.techchallenge.application.dto.request.TipoUsuarioRequest;
import com.postech.techchallenge.application.dto.response.TipoUsuarioResponse;
import com.postech.techchallenge.application.mapper.TipoUsuarioMapper;
import com.postech.techchallenge.application.service.TipoUsuarioService;
import com.postech.techchallenge.domain.repository.TipoUsuarioRepository;
import com.postech.techchallenge.domain.exception.TipoUsuarioNaoEncontradoException;

@Service
public class TipoUsuarioServiceImpl implements TipoUsuarioService {

    private final TipoUsuarioRepository repository;

    public TipoUsuarioServiceImpl(TipoUsuarioRepository repository) {
        this.repository = repository;
    }

    @Override
    public TipoUsuarioResponse criar(TipoUsuarioRequest request) {
        var entity = TipoUsuarioMapper.toEntity(request);
        var salvo = repository.save(entity);
        return TipoUsuarioMapper.toResponse(salvo);
    }

    @Override
    public TipoUsuarioResponse buscarPorId(Long id) {
        var usuario = repository.findById(id)
                .orElseThrow(() -> new TipoUsuarioNaoEncontradoException(id));

        return TipoUsuarioMapper.toResponse(usuario);
    }

    @Override
    public List<TipoUsuarioResponse> listarTodos() {
        return repository.findAll()
                .stream()
                .map(TipoUsuarioMapper::toResponse)
                .toList();
    }

    @Override
    public void deletar(Long id) {
        if (!repository.existsById(id)) {
            throw new TipoUsuarioNaoEncontradoException(id);
        }
        repository.deleteById(id);
    }

    @Override
    public TipoUsuarioResponse atualizar(Long id, TipoUsuarioRequest request) {
        var restauranteExistente = repository.findById(id)
                .orElseThrow(() -> new TipoUsuarioNaoEncontradoException(id));

        restauranteExistente.setNome(request.getNome());

        var atualizado = repository.save(restauranteExistente);
        return TipoUsuarioMapper.toResponse(atualizado);
    }
}
