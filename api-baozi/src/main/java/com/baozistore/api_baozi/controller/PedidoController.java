package com.baozistore.api_baozi.controller;

import com.baozistore.api_baozi.model.Pedido;
import com.baozistore.api_baozi.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    @Autowired
    private PedidoRepository repository;

    @PostMapping // Criar
    public Pedido criar(@RequestBody Pedido pedido) {
        return repository.save(pedido);
    }

    @GetMapping // Listar todos
    public List<Pedido> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}") // Consultar por ID
    public Pedido buscarPorId(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}") // Apagar
    public void deletar(@PathVariable Long id) {
        repository.deleteById(id);
    }
}