package com.postech.techchallenge.domain.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.postech.techchallenge.domain.entities.TipoUsuario;

public interface TipoUsuarioRepository extends JpaRepository<TipoUsuario, Long> {
}
