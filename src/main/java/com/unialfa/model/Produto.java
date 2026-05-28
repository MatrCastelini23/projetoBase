package com.unialfa.model;

public class Produto {
    private Long id;
    private String nome;
    private String descricao;
    private Float preco;
    private Integer qtd;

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

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Float getPreco() {
        return preco;
    }

    public void setPreco(Float preco) {
        this.preco = preco;
    }

    public Integer getQtd() {
        return qtd;
    }

    public void setQtd(Integer qtd) {
        this.qtd = qtd;
    }


    @Override
    public String toString() {
        return "Produto{" + "" +
                  "id" + id + '\'' +
                  "nome=" + nome  + '\''
                + "descricao='" + descricao + '\'' +
                ", preco=" + preco +
                ", qtd=" + qtd +
                '}';
    }
}
