package com.postech.techchallenge.interfaces.controller;

import org.springframework.web.bind.annotation.*;

import com.postech.techchallenge.application.dto.request.RestauranteRequest;
import com.postech.techchallenge.application.dto.response.RestauranteResponse;
import com.postech.techchallenge.application.service.RestauranteService;
import com.postech.techchallenge.interfaces.controller.swagger.RestauranteSwaggerOperations;

import java.util.List;

@RestController
@RequestMapping("/restaurantes")
public class RestauranteController implements RestauranteSwaggerOperations {

    private final RestauranteService service;

    public RestauranteController(RestauranteService service) {
        this.service = service;
    }

    @Override
    @PostMapping
    public RestauranteResponse criar(@RequestBody RestauranteRequest request) {
        return service.criar(request);
    }

    @Override
    @GetMapping("/{id}")
    public RestauranteResponse buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @Override
    @GetMapping
    public List<RestauranteResponse> listar() {
        return service.listarTodos();
    }

    @Override
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }

    @Override
    @PutMapping("/{id}")
    public RestauranteResponse atualizar(@PathVariable Long id, @RequestBody RestauranteRequest request) {
        return service.atualizar(id, request);
    }
    
}
