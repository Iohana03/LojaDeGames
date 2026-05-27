package com.generation.games.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.generation.games.model.Produto;
import com.generation.games.repository.ProdutoRepository;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/produtos")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class ProdutoController {

	 @Autowired
	    private ProdutoRepository repository;

	    @GetMapping
	    public ResponseEntity<List<Produto>> getAll() {
	        return ResponseEntity.ok(repository.findAll());
	    }

	    @GetMapping("/{id}")
	    public ResponseEntity<Produto> getById(@PathVariable Long id) {
	        return repository.findById(id)
	                .map(resp -> ResponseEntity.ok(resp))
	                .orElse(ResponseEntity.notFound().build());
	    }

	    @GetMapping("/nome/{nome}")
	    public ResponseEntity<List<Produto>> getByNome(@PathVariable String nome) {
	        return ResponseEntity.ok(repository.findAllByNomeContainingIgnoreCase(nome));
	    }

	    @PostMapping
	    public ResponseEntity<Produto> post(@Valid @RequestBody Produto produto) {
	        return ResponseEntity.status(201).body(repository.save(produto));
	    }

	    @PutMapping
	    public ResponseEntity<Produto> put(@Valid @RequestBody Produto produto) {
	        return repository.findById(produto.getId())
	                .map(resp -> ResponseEntity.ok(repository.save(produto)))
	                .orElse(ResponseEntity.notFound().build());
	    }

	    @DeleteMapping("/{id}")
	    public void delete(@PathVariable Long id) {
	        repository.deleteById(id);
	    }
	}

