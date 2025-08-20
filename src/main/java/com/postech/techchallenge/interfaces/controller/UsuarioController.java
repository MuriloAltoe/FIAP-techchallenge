package com.postech.techchallenge.interfaces.controller;

import org.springframework.web.bind.annotation.*;

import com.postech.techchallenge.application.dto.request.UsuarioRequest;
import com.postech.techchallenge.application.dto.response.UsuarioResponse;
import com.postech.techchallenge.application.service.UsuarioService;
import com.postech.techchallenge.interfaces.controller.swagger.UsuarioSwaggerOperations;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController implements UsuarioSwaggerOperations {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    @Override
    @PostMapping
    public UsuarioResponse criar(@RequestBody UsuarioRequest request) {
        return service.criar(request);
    }

    @Override
    @GetMapping("/{id}")
    public UsuarioResponse buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @Override
    @GetMapping
    public List<UsuarioResponse> listar() {
        return service.listarTodos();
    }

    @Override
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }

    @Override
    @PutMapping("/{id}")
    public UsuarioResponse atualizar(@PathVariable Long id, @RequestBody UsuarioRequest request) {
        return service.atualizar(id, request);
    }

    @Override
    @PutMapping("senha/{id}")
    public void atualizarSenha(@PathVariable Long id, @RequestParam String novaSenha) {
        service.atualizarSenha(id, novaSenha);
    }

    @Override
    @PostMapping("/login")
    public UsuarioResponse login(@RequestParam String userLogin, @RequestParam String senha) {
        return service.login(userLogin, senha);
    }

    @Override
    @PutMapping("tipo/{id}")
    public void atualizarTipoUsuario(@PathVariable Long id, @RequestParam Long tipoUsuarioId) {
        service.atualizarTipoUsuario(id, tipoUsuarioId);
    }

}
