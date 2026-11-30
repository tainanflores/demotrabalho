package com.example.demotrabalho.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demotrabalho.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

}
