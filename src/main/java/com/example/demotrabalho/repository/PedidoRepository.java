package com.example.demotrabalho.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demotrabalho.model.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {

}
