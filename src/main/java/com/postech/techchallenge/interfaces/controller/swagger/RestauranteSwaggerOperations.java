package com.postech.techchallenge.interfaces.controller.swagger;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.*;
import io.swagger.v3.oas.annotations.media.*;

import java.util.List;

import com.postech.techchallenge.application.dto.request.RestauranteRequest;
import com.postech.techchallenge.application.dto.response.RestauranteResponse;

public interface RestauranteSwaggerOperations {

        @Operation(summary = "Cria um novo restaurante", description = "Recebe dados de um restaurante e o salva no sistema")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "200", description = "Restaurante criado com sucesso", content = @Content(mediaType = "application/json", schema = @Schema(implementation = RestauranteResponse.class))),
                        @ApiResponse(responseCode = "400", description = "Dados inválidos"),
                        @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
        })
        RestauranteResponse criar(RestauranteRequest request);

        @Operation(summary = "Busca um restaurante pelo ID")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "200", description = "Restaurante encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = RestauranteResponse.class))),
                        @ApiResponse(responseCode = "404", description = "Restaurante não encontrado")
        })
        RestauranteResponse buscar(Long id);

        @Operation(summary = "Lista todos os restaurantes")
        @ApiResponse(responseCode = "200", description = "Lista de restaurantes retornada com sucesso")
        List<RestauranteResponse> listar();

        @Operation(summary = "Remove um restaurante pelo ID")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "204", description = "Restaurante removido com sucesso"),
                        @ApiResponse(responseCode = "404", description = "Restaurante não encontrado")
        })
        void deletar(Long id);

        @Operation(summary = "Atualiza um restaurante existente")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "200", description = "Restaurante atualizado com sucesso", content = @Content(mediaType = "application/json", schema = @Schema(implementation = RestauranteResponse.class))),
                        @ApiResponse(responseCode = "400", description = "Dados inválidos"),
                        @ApiResponse(responseCode = "404", description = "Restaurante não encontrado"),
                        @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
        })
        RestauranteResponse atualizar(Long id, RestauranteRequest request);

}
