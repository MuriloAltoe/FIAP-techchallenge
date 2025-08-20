package com.postech.techchallenge.repository;

import com.postech.techchallenge.application.dto.request.TipoUsuarioRequest;
import com.postech.techchallenge.application.dto.response.TipoUsuarioResponse;
import com.postech.techchallenge.application.mapper.TipoUsuarioMapper;
import com.postech.techchallenge.application.service.impl.TipoUsuarioServiceImpl;
import com.postech.techchallenge.domain.entities.TipoUsuario;
import com.postech.techchallenge.domain.exception.TipoUsuarioNaoEncontradoException;
import com.postech.techchallenge.domain.repository.TipoUsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class TipoUsuarioServiceImplTest {

    @Mock
    private TipoUsuarioRepository repository;

    @InjectMocks
    private TipoUsuarioServiceImpl service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    private TipoUsuarioRequest criarRequest() {
        TipoUsuarioRequest req = new TipoUsuarioRequest();
        req.setNome("Administrador");
        return req;
    }

    private TipoUsuario criarEntity() {
        TipoUsuario entity = new TipoUsuario();
        entity.setId(1L);
        entity.setNome("Administrador");
        return entity;
    }

    @Test
    void deveCriarTipoUsuario() {
        var request = criarRequest();
        var entity = TipoUsuarioMapper.toEntity(request);
        entity.setId(1L);

        when(repository.save(any(TipoUsuario.class))).thenReturn(entity);

        TipoUsuarioResponse response = service.criar(request);

        assertNotNull(response);
        assertEquals("Administrador", response.getNome());
        verify(repository, times(1)).save(any(TipoUsuario.class));
    }

    @Test
    void deveBuscarPorIdQuandoExistir() {
        var entity = criarEntity();

        when(repository.findById(1L)).thenReturn(Optional.of(entity));

        TipoUsuarioResponse response = service.buscarPorId(1L);

        assertNotNull(response);
        assertEquals("Administrador", response.getNome());
        verify(repository, times(1)).findById(1L);
    }

    @Test
    void deveLancarExcecaoQuandoBuscarPorIdInexistente() {
        when(repository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(TipoUsuarioNaoEncontradoException.class, () -> service.buscarPorId(1L));
    }

    @Test
    void deveListarTodos() {
        var entity = criarEntity();

        when(repository.findAll()).thenReturn(List.of(entity));

        var lista = service.listarTodos();

        assertEquals(1, lista.size());
        assertEquals("Administrador", lista.get(0).getNome());
        verify(repository, times(1)).findAll();
    }

    @Test
    void deveDeletarQuandoExistir() {
        when(repository.existsById(1L)).thenReturn(true);

        service.deletar(1L);

        verify(repository, times(1)).deleteById(1L);
    }

    @Test
    void deveLancarExcecaoAoDeletarQuandoNaoExistir() {
        when(repository.existsById(1L)).thenReturn(false);

        assertThrows(TipoUsuarioNaoEncontradoException.class, () -> service.deletar(1L));
    }

    @Test
    void deveAtualizarTipoUsuario() {
        var entity = criarEntity();
        var request = new TipoUsuarioRequest();
        request.setNome("Cliente");

        when(repository.findById(1L)).thenReturn(Optional.of(entity));
        when(repository.save(any(TipoUsuario.class))).thenReturn(entity);

        TipoUsuarioResponse response = service.atualizar(1L, request);

        assertNotNull(response);
        assertEquals("Cliente", response.getNome());
        verify(repository, times(1)).findById(1L);
        verify(repository, times(1)).save(any(TipoUsuario.class));
    }
}
