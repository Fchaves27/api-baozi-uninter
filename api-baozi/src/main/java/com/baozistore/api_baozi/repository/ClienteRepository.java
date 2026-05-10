package com.baozistore.api_baozi.repository;
import com.baozistore.api_baozi.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {}