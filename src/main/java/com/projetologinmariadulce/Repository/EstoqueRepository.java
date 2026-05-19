package com.projetologinmariadulce.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetologinmariadulce.Entity.Estoque;

public interface EstoqueRepository extends JpaRepository<Estoque, Long> {
	Estoque findByUsername(String username);
}

