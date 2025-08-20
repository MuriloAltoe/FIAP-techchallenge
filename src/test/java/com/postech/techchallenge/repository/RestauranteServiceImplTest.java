package com.postech.techchallenge.repository;

import com.postech.techchallenge.application.dto.request.RestauranteRequest;
import com.postech.techchallenge.application.dto.response.RestauranteResponse;
import com.postech.techchallenge.application.service.impl.RestauranteServiceImpl;
import com.postech.techchallenge.domain.entities.Restaurante;
import com.postech.techchallenge.domain.exception.RestauranteNaoEncontradoException;
import com.postech.techchallenge.domain.repository.RestauranteRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

public class RestauranteServiceImplTest {

    @Mock
    private RestauranteRepository repository;

    @InjectMocks
    private RestauranteServiceImpl service;

    private Restaurante restaurante;
    private RestauranteRequest request;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);

        restaurante = new Restaurante();
        restaurante.setId(1L);
        restaurante.setNome("Restaurante A");
        restaurante.setEndereco("Rua Principal, 123");
        restaurante.setTipoDeCozinha("Italiana");
        restaurante.setHorarioAbertura(LocalTime.of(10, 0));
        restaurante.setHorarioFechamento(LocalTime.of(22, 0));

        request = new RestauranteRequest();
        request.setNome("Restaurante A");
        request.setEndereco("Rua Principal, 123");
        request.setTipoDeCozinha("Italiana");
        request.setHorarioAbertura(LocalTime.of(10, 0));
        request.setHorarioFechamento(LocalTime.of(22, 0));
    }

    @Test
    void deveCriarRestaurante() {
        when(repository.save(any(Restaurante.class))).thenReturn(restaurante);

        RestauranteResponse response = service.criar(request);

        assertThat(response.getNome()).isEqualTo("Restaurante A");
        verify(repository).save(any(Restaurante.class));
    }

    @Test
    void deveBuscarRestaurantePorId() {
        when(repository.findById(1L)).thenReturn(Optional.of(restaurante));

        RestauranteResponse response = service.buscarPorId(1L);

        assertThat(response.getNome()).isEqualTo("Restaurante A");
    }

    @Test
    void deveLancarExcecaoAoBuscarRestauranteNaoEncontrado() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.buscarPorId(99L))
                .isInstanceOf(RestauranteNaoEncontradoException.class);
    }

    @Test
    void deveListarTodosRestaurantes() {
        when(repository.findAll()).thenReturn(List.of(restaurante));

        List<RestauranteResponse> restaurantes = service.listarTodos();

        assertThat(restaurantes).hasSize(1);
        assertThat(restaurantes.get(0).getNome()).isEqualTo("Restaurante A");
    }

    @Test
    void deveDeletarRestauranteExistente() {
        when(repository.existsById(1L)).thenReturn(true);

        service.deletar(1L);

        verify(repository).deleteById(1L);
    }

    @Test
    void deveLancarExcecaoAoDeletarRestauranteNaoEncontrado() {
        when(repository.existsById(99L)).thenReturn(false);

        assertThatThrownBy(() -> service.deletar(99L))
                .isInstanceOf(RestauranteNaoEncontradoException.class);
    }

    @Test
    void deveAtualizarRestaurante() {
        when(repository.findById(1L)).thenReturn(Optional.of(restaurante));
        when(repository.save(any(Restaurante.class))).thenReturn(restaurante);

        RestauranteResponse response = service.atualizar(1L, request);

        assertThat(response.getTipoDeCozinha()).isEqualTo("Italiana");
        verify(repository).save(restaurante);
    }

    @Test
    void deveLancarExcecaoAoAtualizarRestauranteNaoEncontrado() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.atualizar(99L, request))
                .isInstanceOf(RestauranteNaoEncontradoException.class);
    }
}
