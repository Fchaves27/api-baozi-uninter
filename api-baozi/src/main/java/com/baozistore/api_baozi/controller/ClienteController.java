package com.baozistore.api_baozi.controller;

import com.baozistore.api_baozi.model.Cliente;
import com.baozistore.api_baozi.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired
    private ClienteRepository repository;

    @PostMapping // Criar [cite: 86]
    public Cliente criar(@RequestBody Cliente cliente) {
        return repository.save(cliente);
    }

    @GetMapping // Listar todos [cite: 88]
    public List<Cliente> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}") // Consultar por ID [cite: 87]
    public Cliente buscarPorId(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}") // Apagar [cite: 89]
    public void deletar(@PathVariable Long id) {
        repository.deleteById(id);
    }
}