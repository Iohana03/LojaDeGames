package com.generation.games.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Entity
@Table(name = "tb_produtos")
public class Produto {

	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @NotBlank(message = "O nome é obrigatório!")
	    private String nome;

	    @NotNull(message = "O preço é obrigatório!")
	    @Positive(message = "O preço deve ser positivo!")
	    private Double preco;

	    private String plataforma;

	    @ManyToOne
	    @JsonIgnoreProperties("produtos")
	    private Categoria categoria;

	    public Long getId() {
	        return id;
	    }

	    public void setId(Long id) {
	        this.id = id;
	    }

	    public String getNome() {
	        return nome;
	    }

	    public void setNome(String nome) {
	        this.nome = nome;
	    }

	    public Double getPreco() {
	        return preco;
	    }

	    public void setPreco(Double preco) {
	        this.preco = preco;
	    }

	    public String getPlataforma() {
	        return plataforma;
	    }

	    public void setPlataforma(String plataforma) {
	        this.plataforma = plataforma;
	    }

	    public Categoria getCategoria() {
	        return categoria;
	    }

	    public void setCategoria(Categoria categoria) {
	        this.categoria = categoria;
	    }
}
