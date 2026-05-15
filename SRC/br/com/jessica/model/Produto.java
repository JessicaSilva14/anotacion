package br.com.jessicasilva.model;

import br.com.jessicasilva.anotacao.Tabela;

@Tabela("tb_produtos") // Aplicando a anotação com o nome da tabela
public class Produto {
    
    private Long id;
    private String nome;
    private Double preco;

    // Construtor padrão
    public Produto() {
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        box.id = id;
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
}