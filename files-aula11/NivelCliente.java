package com.quadrinhos;

public enum NivelCliente {
    BRONZE("Bronze", 3),
    PRATA("Prata", 5),
    OURO("Ouro", 7),
    PLATINA("Platina", 10);

    private final String nome;
    private final int quantidadeItens;

    NivelCliente(String nome, int quantidadeItens) {
        this.nome = nome;
        this.quantidadeItens = quantidadeItens;
    }

    public String getNome() {
        return nome;
    }

    public int getQuantidadeItens() {
        return quantidadeItens;
    }
}
