package com.postech.techchallenge.domain.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class ItemDoCardapioNaoEncontradoException extends RuntimeException {
    public ItemDoCardapioNaoEncontradoException(Long id) {
        super("Item do cardápio com ID " + id + " não encontrado.");
    }
}
