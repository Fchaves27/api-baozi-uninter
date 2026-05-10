package com.baozistore.api_baozi.repository;

import com.baozistore.api_baozi.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}