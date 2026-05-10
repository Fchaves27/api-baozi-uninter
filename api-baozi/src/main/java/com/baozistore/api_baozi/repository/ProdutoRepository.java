package com.baozistore.api_baozi.repository;

import com.baozistore.api_baozi.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}