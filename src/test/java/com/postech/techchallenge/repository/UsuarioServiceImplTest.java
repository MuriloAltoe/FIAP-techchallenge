package com.postech.techchallenge.repository;

import com.postech.techchallenge.application.dto.request.UsuarioRequest;
import com.postech.techchallenge.application.dto.response.UsuarioResponse;
import com.postech.techchallenge.application.service.impl.UsuarioServiceImpl;
import com.postech.techchallenge.domain.entities.TipoUsuario;
import com.postech.techchallenge.domain.entities.Usuario;
import com.postech.techchallenge.domain.exception.LoginNaoEncontradoException;
import com.postech.techchallenge.domain.exception.UsuarioNaoEncontradoException;
import com.postech.techchallenge.domain.repository.TipoUsuarioRepository;
import com.postech.techchallenge.domain.repository.UsuarioRepository;
import com.postech.techchallenge.infrastructure.config.EncryptionHelper;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class UsuarioServiceImplTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @Mock
    private TipoUsuarioRepository tipoUsuarioRepository;

    @Mock
    private EncryptionHelper encryptionHelper;

    @InjectMocks
    private UsuarioServiceImpl usuarioService;

    private Usuario usuario;
    private UsuarioRequest request;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        usuario = new Usuario();
        usuario.setId(1L);
        usuario.setNome("Murilo");
        usuario.setEmail("murilo@test.com");
        usuario.setUserLogin("murilo123");
        usuario.setSenha("encrypted");

        request = new UsuarioRequest();
        request.setNome("Murilo");
        request.setEmail("murilo@test.com");
        request.setUserLogin("murilo123");
        request.setSenha("1234");
        request.setTipoUsuarioId(1L);

        TipoUsuario tipo = new TipoUsuario();
        tipo.setId(1L);
        tipo.setNome("Cliente");
        usuario.setTipoUsuario(tipo);
    }

    @Test
    void deveCriarUsuario() {
        when(encryptionHelper.encrypt("1234")).thenReturn("encrypted");
        when(usuarioRepository.save(any(Usuario.class))).thenReturn(usuario);

        UsuarioResponse response = usuarioService.criar(request);

        assertThat(response.getNome()).isEqualTo("Murilo");
        verify(usuarioRepository).save(any(Usuario.class));
    }

    @Test
    void deveBuscarUsuarioPorId() {
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));

        UsuarioResponse response = usuarioService.buscarPorId(1L);

        assertThat(response.getNome()).isEqualTo("Murilo");
    }

    @Test
    void deveLancarExcecaoQuandoUsuarioNaoEncontradoPorId() {
        when(usuarioRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> usuarioService.buscarPorId(99L))
                .isInstanceOf(UsuarioNaoEncontradoException.class);
    }

    @Test
    void deveListarTodosUsuarios() {
        when(usuarioRepository.findAll()).thenReturn(List.of(usuario));

        List<UsuarioResponse> usuarios = usuarioService.listarTodos();

        assertThat(usuarios).hasSize(1);
        assertThat(usuarios.get(0).getNome()).isEqualTo("Murilo");
    }

    @Test
    void deveDeletarUsuario() {
        when(usuarioRepository.existsById(1L)).thenReturn(true);

        usuarioService.deletar(1L);

        verify(usuarioRepository).deleteById(1L);
    }

    @Test
    void deveLancarExcecaoAoDeletarUsuarioInexistente() {
        when(usuarioRepository.existsById(99L)).thenReturn(false);

        assertThatThrownBy(() -> usuarioService.deletar(99L))
                .isInstanceOf(UsuarioNaoEncontradoException.class);
    }

    @Test
    void deveAtualizarUsuario() {
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));
        when(encryptionHelper.encrypt("1234")).thenReturn("encrypted");
        when(usuarioRepository.save(any(Usuario.class))).thenReturn(usuario);

        UsuarioResponse response = usuarioService.atualizar(1L, request);

        assertThat(response.getNome()).isEqualTo("Murilo");
        verify(usuarioRepository).save(usuario);
    }

    @Test
    void deveAtualizarSenha() {
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));
        when(encryptionHelper.encrypt("novaSenha")).thenReturn("encrypted");

        usuarioService.atualizarSenha(1L, "novaSenha");

        assertThat(usuario.getSenha()).isEqualTo("encrypted");
        verify(usuarioRepository).save(usuario);
    }

    @Test
    void deveFazerLoginComSucesso() {
        when(usuarioRepository.findByUserLogin("murilo123")).thenReturn(Optional.of(usuario));
        when(encryptionHelper.decrypt("encrypted")).thenReturn("1234");

        UsuarioResponse response = usuarioService.login("murilo123", "1234");

        assertThat(response.getEmail()).isEqualTo("murilo@test.com");
    }

    @Test
    void deveLancarExcecaoQuandoLoginNaoEncontrado() {
        when(usuarioRepository.findByUserLogin("naoExiste")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> usuarioService.login("naoExiste", "1234"))
                .isInstanceOf(LoginNaoEncontradoException.class);
    }

    @Test
    void deveLancarExcecaoQuandoSenhaInvalida() {
        when(usuarioRepository.findByUserLogin("murilo123")).thenReturn(Optional.of(usuario));
        when(encryptionHelper.decrypt("encrypted")).thenReturn("1234");

        assertThatThrownBy(() -> usuarioService.login("murilo123", "errada"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Senha inválida.");
    }

    @Test
    void deveAtualizarTipoUsuario() {
        TipoUsuario tipoUsuario = new TipoUsuario();
        tipoUsuario.setId(2L);
        tipoUsuario.setNome("Admin");

        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));
        when(tipoUsuarioRepository.findById(2L)).thenReturn(Optional.of(tipoUsuario));

        usuarioService.atualizarTipoUsuario(1L, 2L);

        assertThat(usuario.getTipoUsuario()).isEqualTo(tipoUsuario);
        verify(usuarioRepository).save(usuario);
    }

    @Test
    void deveLancarExcecaoQuandoUsuarioNaoEncontradoAoAtualizarTipo() {
        when(usuarioRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> usuarioService.atualizarTipoUsuario(99L, 2L))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Usuário não encontrado.");
    }

    @Test
    void deveLancarExcecaoQuandoTipoUsuarioNaoEncontrado() {
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));
        when(tipoUsuarioRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> usuarioService.atualizarTipoUsuario(1L, 99L))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Tipo de usuário inválido.");
    }
}
