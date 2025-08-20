package com.postech.techchallenge.domain.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.postech.techchallenge.domain.entities.Restaurante;

public interface RestauranteRepository extends JpaRepository<Restaurante, Long> {
}
