package com.postech.techchallenge.interfaces.controller;

import org.springframework.web.bind.annotation.*;

import com.postech.techchallenge.application.dto.request.TipoUsuarioRequest;
import com.postech.techchallenge.application.dto.response.TipoUsuarioResponse;
import com.postech.techchallenge.application.service.TipoUsuarioService;
import com.postech.techchallenge.interfaces.controller.swagger.TipoUsuarioSwaggerOperations;

import java.util.List;

@RestController
@RequestMapping("/tipos-usuario")
public class TipoUsuarioController implements TipoUsuarioSwaggerOperations {

    private final TipoUsuarioService service;

    public TipoUsuarioController(TipoUsuarioService service) {
        this.service = service;
    }

    @Override
    @PostMapping
    public TipoUsuarioResponse criar(@RequestBody TipoUsuarioRequest request) {
        return service.criar(request);
    }

    @Override
    @GetMapping("/{id}")
    public TipoUsuarioResponse buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @Override
    @GetMapping
    public List<TipoUsuarioResponse> listar() {
        return service.listarTodos();
    }

    @Override
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }

    @Override
    @PutMapping("/{id}")
    public TipoUsuarioResponse atualizar(@PathVariable Long id, @RequestBody TipoUsuarioRequest request) {
        return service.atualizar(id, request);
    }
    
}
