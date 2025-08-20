package com.postech.techchallenge.interfaces.controller.swagger;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.*;
import io.swagger.v3.oas.annotations.media.*;

import java.util.List;

import com.postech.techchallenge.application.dto.request.ItemDoCardapioRequest;
import com.postech.techchallenge.application.dto.response.ItemDoCardapioResponse;

public interface ItemDoCardapioSwaggerOperations {

        @Operation(summary = "Cria um novo item do cardápio", description = "Recebe dados de um item do cardápio e o salva no sistema")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "200", description = "Item do cardápio criado com sucesso", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ItemDoCardapioResponse.class))),
                        @ApiResponse(responseCode = "400", description = "Dados inválidos"),
                        @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
        })
        ItemDoCardapioResponse criar(ItemDoCardapioRequest request);

        @Operation(summary = "Busca um item do cardápio pelo ID")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "200", description = "Item do cardápio encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ItemDoCardapioResponse.class))),
                        @ApiResponse(responseCode = "404", description = "Item do cardápio não encontrado")
        })
        ItemDoCardapioResponse buscar(Long id);

        @Operation(summary = "Lista todos os itens do cardápio")
        @ApiResponse(responseCode = "200", description = "Lista de itens do cardápio retornada com sucesso")
        List<ItemDoCardapioResponse> listar();

        @Operation(summary = "Remove um item do cardápio pelo ID")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "204", description = "Item do cardápio removido com sucesso"),
                        @ApiResponse(responseCode = "404", description = "Item do cardápio não encontrado")
        })
        void deletar(Long id);

        @Operation(summary = "Atualiza um item do cardápio existente")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "200", description = "Item do cardápio atualizado com sucesso", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ItemDoCardapioResponse.class))),
                        @ApiResponse(responseCode = "400", description = "Dados inválidos"),
                        @ApiResponse(responseCode = "404", description = "Item do cardápio não encontrado"),
                        @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
        })
        ItemDoCardapioResponse atualizar(Long id, ItemDoCardapioRequest request);

}
