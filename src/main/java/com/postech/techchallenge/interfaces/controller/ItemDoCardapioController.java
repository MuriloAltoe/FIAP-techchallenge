package com.postech.techchallenge.interfaces.controller;

import org.springframework.web.bind.annotation.*;

import com.postech.techchallenge.application.dto.request.ItemDoCardapioRequest;
import com.postech.techchallenge.application.dto.response.ItemDoCardapioResponse;
import com.postech.techchallenge.application.service.ItemDoCardapioService;
import com.postech.techchallenge.interfaces.controller.swagger.ItemDoCardapioSwaggerOperations;

import java.util.List;

@RestController
@RequestMapping("/itens-do-cardapio")
public class ItemDoCardapioController implements ItemDoCardapioSwaggerOperations {

    private final ItemDoCardapioService service;

    public ItemDoCardapioController(ItemDoCardapioService service) {
        this.service = service;
    }

    @Override
    @PostMapping
    public ItemDoCardapioResponse criar(@RequestBody ItemDoCardapioRequest request) {
        return service.criar(request);
    }

    @Override
    @GetMapping("/{id}")
    public ItemDoCardapioResponse buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @Override
    @GetMapping
    public List<ItemDoCardapioResponse> listar() {
        return service.listarTodos();
    }

    @Override
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }

    @Override
    @PutMapping("/{id}")
    public ItemDoCardapioResponse atualizar(@PathVariable Long id, @RequestBody ItemDoCardapioRequest request) {
        return service.atualizar(id, request);
    }
    
}
