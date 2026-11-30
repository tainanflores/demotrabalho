package com.example.demotrabalho.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demotrabalho.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {

}
