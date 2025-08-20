package com.postech.techchallenge.interfaces.controller.swagger;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.*;
import io.swagger.v3.oas.annotations.media.*;

import java.util.List;

import com.postech.techchallenge.application.dto.request.TipoUsuarioRequest;
import com.postech.techchallenge.application.dto.response.TipoUsuarioResponse;

public interface TipoUsuarioSwaggerOperations {

        @Operation(summary = "Cria um novo tipo de usuário", description = "Recebe dados de um tipo de usuário e o salva no sistema")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "200", description = "Tipo de usuário criado com sucesso", content = @Content(mediaType = "application/json", schema = @Schema(implementation = TipoUsuarioResponse.class))),
                        @ApiResponse(responseCode = "400", description = "Dados inválidos"),
                        @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
        })
        TipoUsuarioResponse criar(TipoUsuarioRequest request);

        @Operation(summary = "Busca um tipo de usuário pelo ID")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "200", description = "Tipo de usuário encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = TipoUsuarioResponse.class))),
                        @ApiResponse(responseCode = "404", description = "Tipo de usuário não encontrado")
        })
        TipoUsuarioResponse buscar(Long id);

        @Operation(summary = "Lista todos os tipos de usuários")
        @ApiResponse(responseCode = "200", description = "Lista de tipos de usuários retornada com sucesso")
        List<TipoUsuarioResponse> listar();

        @Operation(summary = "Remove um tipo de usuário pelo ID")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "204", description = "Tipo de usuário removido com sucesso"),
                        @ApiResponse(responseCode = "404", description = "Tipo de usuário não encontrado")
        })
        void deletar(Long id);

        @Operation(summary = "Atualiza um tipo de usuário existente")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "200", description = "Tipo de usuário atualizado com sucesso", content = @Content(mediaType = "application/json", schema = @Schema(implementation = TipoUsuarioResponse.class))),
                        @ApiResponse(responseCode = "400", description = "Dados inválidos"),
                        @ApiResponse(responseCode = "404", description = "Tipo de usuário não encontrado"),
                        @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
        })
        TipoUsuarioResponse atualizar(Long id, TipoUsuarioRequest request);

}
