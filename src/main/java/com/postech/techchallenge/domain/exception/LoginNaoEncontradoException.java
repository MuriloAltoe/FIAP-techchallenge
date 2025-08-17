package com.postech.techchallenge.domain.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class LoginNaoEncontradoException extends RuntimeException {
    public LoginNaoEncontradoException(String login) {
        super("Não foi encontrado usuário com o login: " + login);
    }
}
