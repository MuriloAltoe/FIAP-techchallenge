package com.postech.techchallenge.application.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.postech.techchallenge.application.dto.request.UsuarioRequest;
import com.postech.techchallenge.application.dto.response.UsuarioResponse;
import com.postech.techchallenge.application.mapper.UsuarioMapper;
import com.postech.techchallenge.application.service.UsuarioService;
import com.postech.techchallenge.domain.repository.UsuarioRepository;
import com.postech.techchallenge.domain.exception.LoginNaoEncontradoException;
import com.postech.techchallenge.domain.exception.UsuarioNaoEncontradoException;
import com.postech.techchallenge.infrastructure.config.EncryptionHelper;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository repository;
    private final EncryptionHelper encryptionHelper;

    public UsuarioServiceImpl(UsuarioRepository repository, EncryptionHelper encryptionHelper) {
        this.repository = repository;
        this.encryptionHelper = encryptionHelper;
    }

    @Override
    public UsuarioResponse criar(UsuarioRequest request) {
        var entity = UsuarioMapper.toEntity(request);
        entity.setSenha(encryptionHelper.encrypt(request.getSenha())); // Criptografar a senha
        var salvo = repository.save(entity);
        return UsuarioMapper.toResponse(salvo);
    }

    @Override
    public UsuarioResponse buscarPorId(Long id) {
        var usuario = repository.findById(id)
                .orElseThrow(() -> new UsuarioNaoEncontradoException(id));

        return UsuarioMapper.toResponse(usuario);
    }

    @Override
    public List<UsuarioResponse> listarTodos() {
        return repository.findAll()
                .stream()
                .map(UsuarioMapper::toResponse)
                .toList();
    }

    @Override
    public void deletar(Long id) {
        if (!repository.existsById(id)) {
            throw new UsuarioNaoEncontradoException(id);
        }
        repository.deleteById(id);
    }

    @Override
    public UsuarioResponse atualizar(Long id, UsuarioRequest request) {
        var usuarioExistente = repository.findById(id)
                .orElseThrow(() -> new UsuarioNaoEncontradoException(id));

        usuarioExistente.setNome(request.getNome());
        usuarioExistente.setEmail(request.getEmail());
        usuarioExistente.setUserLogin(request.getUserLogin());
        usuarioExistente.setSenha(encryptionHelper.encrypt(request.getSenha())); // Criptografar a senha
        usuarioExistente.setUltimaAlteracao(java.time.LocalDate.now());

        var atualizado = repository.save(usuarioExistente);
        return UsuarioMapper.toResponse(atualizado);
    }

    @Override
    public void atualizarSenha(Long id, String novaSenha) {
        var usuarioExistente = repository.findById(id)
                .orElseThrow(() -> new UsuarioNaoEncontradoException(id));

        usuarioExistente.setSenha(encryptionHelper.encrypt(novaSenha)); // Criptografar a senha
        usuarioExistente.setUltimaAlteracao(java.time.LocalDate.now());

        repository.save(usuarioExistente);
    }

    @Override
    public UsuarioResponse login(String userLogin, String senha) {
        var usuario = repository.findByUserLogin(userLogin)
                .orElseThrow(() -> new LoginNaoEncontradoException(userLogin));

        String senhaDescriptografada = encryptionHelper.decrypt(usuario.getSenha());
        if (!senha.equals(senhaDescriptografada)) {
            throw new IllegalArgumentException("Senha inválida.");
        }

        return UsuarioMapper.toResponse(usuario);
    }
}
