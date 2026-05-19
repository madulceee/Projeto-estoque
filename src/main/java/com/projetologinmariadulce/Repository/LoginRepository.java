package com.projetologinmariadulce.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetologinmariadulce.Entity.Login;

public interface LoginRepository extends JpaRepository<Login, Long> {
	Login findByUsername(String username);

}
