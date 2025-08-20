package com.postech.techchallenge.interfaces.controller.swagger;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.*;
import io.swagger.v3.oas.annotations.media.*;

import java.util.List;

import com.postech.techchallenge.application.dto.request.UsuarioRequest;
import com.postech.techchallenge.application.dto.response.UsuarioResponse;

public interface UsuarioSwaggerOperations {

        @Operation(summary = "Cria um novo usuário", description = "Recebe dados de um usuário e o salva no sistema")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "200", description = "Usuário criado com sucesso", content = @Content(mediaType = "application/json", schema = @Schema(implementation = UsuarioResponse.class))),
                        @ApiResponse(responseCode = "400", description = "Dados inválidos"),
                        @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
        })
        UsuarioResponse criar(UsuarioRequest request);

        @Operation(summary = "Busca um usuário pelo ID")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "200", description = "Usuário encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = UsuarioResponse.class))),
                        @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
        })
        UsuarioResponse buscar(Long id);

        @Operation(summary = "Lista todos os usuários")
        @ApiResponse(responseCode = "200", description = "Lista de usuários retornada com sucesso")
        List<UsuarioResponse> listar();

        @Operation(summary = "Remove um usuário pelo ID")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "204", description = "Usuário removido com sucesso"),
                        @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
        })
        void deletar(Long id);

        @Operation(summary = "Atualiza um usuário existente")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "200", description = "Usuário atualizado com sucesso", content = @Content(mediaType = "application/json", schema = @Schema(implementation = UsuarioResponse.class))),
                        @ApiResponse(responseCode = "400", description = "Dados inválidos"),
                        @ApiResponse(responseCode = "404", description = "Usuário não encontrado"),
                        @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
        })
        UsuarioResponse atualizar(Long id, UsuarioRequest request);

        @Operation(summary = "Atualiza a senha de um usuário")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "204", description = "Senha atualizada com sucesso"),
                        @ApiResponse(responseCode = "400", description = "Dados inválidos"),
                        @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
        })
        void atualizarSenha(Long id, String novaSenha);

        @Operation(summary = "Realiza login de um usuário")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "200", description = "Login realizado com sucesso", content = @Content(mediaType = "application/json", schema = @Schema(implementation = UsuarioResponse.class))),
                        @ApiResponse(responseCode = "401", description = "Credenciais inválidas"),
                        @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
        })
        UsuarioResponse login(String userLogin, String senha);

        @Operation(summary = "Atualiza o tipo de usuário")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "200", description = "Tipo de usuário atualizado com sucesso", content = @Content(mediaType = "application/json", schema = @Schema(implementation = UsuarioResponse.class))),
                        @ApiResponse(responseCode = "400", description = "Dados inválidos"),
                        @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
        })
        void atualizarTipoUsuario(Long id, Long tipoUsuarioId);

}
