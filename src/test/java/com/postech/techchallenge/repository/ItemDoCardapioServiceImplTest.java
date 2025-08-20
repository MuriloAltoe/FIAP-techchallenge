package com.postech.techchallenge.repository;

import com.postech.techchallenge.application.dto.request.ItemDoCardapioRequest;
import com.postech.techchallenge.application.dto.response.ItemDoCardapioResponse;
import com.postech.techchallenge.application.service.impl.ItemDoCardapioServiceImpl;
import com.postech.techchallenge.domain.entities.ItemDoCardapio;
import com.postech.techchallenge.domain.exception.ItemDoCardapioNaoEncontradoException;
import com.postech.techchallenge.domain.repository.ItemDoCardapioRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

public class ItemDoCardapioServiceImplTest {

    @Mock
    private ItemDoCardapioRepository repository;

    @InjectMocks
    private ItemDoCardapioServiceImpl service;

    private ItemDoCardapio item;
    private ItemDoCardapioRequest request;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);

        item = new ItemDoCardapio();
        item.setId(1L);
        item.setNome("Pizza");
        item.setDescricao("Pizza de Calabresa");
        item.setPreco(45.0);
        item.setDisponivel(true);
        item.setFotoUrl("http://foto.com/pizza.jpg");

        request = new ItemDoCardapioRequest();
        request.setNome("Pizza");
        request.setDescricao("Pizza de Calabresa");
        request.setPreco(45.0);
        request.setDisponivel(true);
        request.setFotoUrl("http://foto.com/pizza.jpg");
    }

    @Test
    void deveCriarItemDoCardapio() {
        when(repository.save(any(ItemDoCardapio.class))).thenReturn(item);

        ItemDoCardapioResponse response = service.criar(request);

        assertThat(response.getNome()).isEqualTo("Pizza");
        verify(repository).save(any(ItemDoCardapio.class));
    }

    @Test
    void deveBuscarItemPorId() {
        when(repository.findById(1L)).thenReturn(Optional.of(item));

        ItemDoCardapioResponse response = service.buscarPorId(1L);

        assertThat(response.getNome()).isEqualTo("Pizza");
    }

    @Test
    void deveLancarExcecaoAoBuscarItemNaoEncontrado() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.buscarPorId(99L))
                .isInstanceOf(ItemDoCardapioNaoEncontradoException.class);
    }

    @Test
    void deveListarTodosItens() {
        when(repository.findAll()).thenReturn(List.of(item));

        List<ItemDoCardapioResponse> itens = service.listarTodos();

        assertThat(itens).hasSize(1);
        assertThat(itens.get(0).getNome()).isEqualTo("Pizza");
    }

    @Test
    void deveDeletarItemExistente() {
        when(repository.existsById(1L)).thenReturn(true);

        service.deletar(1L);

        verify(repository).deleteById(1L);
    }

    @Test
    void deveLancarExcecaoAoDeletarItemNaoEncontrado() {
        when(repository.existsById(99L)).thenReturn(false);

        assertThatThrownBy(() -> service.deletar(99L))
                .isInstanceOf(ItemDoCardapioNaoEncontradoException.class);
    }

    @Test
    void deveAtualizarItem() {
        when(repository.findById(1L)).thenReturn(Optional.of(item));
        when(repository.save(any(ItemDoCardapio.class))).thenReturn(item);

        ItemDoCardapioResponse response = service.atualizar(1L, request);

        assertThat(response.getDescricao()).isEqualTo("Pizza de Calabresa");
        verify(repository).save(item);
    }

    @Test
    void deveLancarExcecaoAoAtualizarItemNaoEncontrado() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.atualizar(99L, request))
                .isInstanceOf(ItemDoCardapioNaoEncontradoException.class);
    }
}
