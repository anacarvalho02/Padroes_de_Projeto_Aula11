package com.quadrinhos;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class CaixaAssinatura {

    private final NivelCliente nivel;
    private final List<Item> itens;
    private final Random random;

    public CaixaAssinatura(NivelCliente nivel) {
        this.nivel = nivel;
        this.itens = new ArrayList<>();
        this.random = new Random();
        gerarItens();
    }

    private void gerarItens() {
        Item[] todosItens = Item.values();
        int quantidade = nivel.getQuantidadeItens();

        for (int i = 0; i < quantidade; i++) {
            int indice = random.nextInt(todosItens.length);
            itens.add(todosItens[indice]);
        }
    }

    public double calcularTotal() {
        return itens.stream().mapToDouble(Item::getPreco).sum();
    }

    public void exibirCaixa() {
        System.out.println("=".repeat(45));
        System.out.printf("  CAIXA DE ASSINATURA - NIVEL %s%n", nivel.getNome().toUpperCase());
        System.out.println("=".repeat(45));
        System.out.printf("  Quantidade de itens: %d%n", nivel.getQuantidadeItens());
        System.out.println("-".repeat(45));
        System.out.printf("  %-20s %10s%n", "Item", "Valor");
        System.out.println("-".repeat(45));

        for (Item item : itens) {
            System.out.printf("  %-20s R$ %7.2f%n", item.getNome(), item.getPreco());
        }

        System.out.println("-".repeat(45));
        System.out.printf("  %-20s R$ %7.2f%n", "TOTAL", calcularTotal());
        System.out.println("=".repeat(45));
    }

    public NivelCliente getNivel() {
        return nivel;
    }

    public List<Item> getItens() {
        return itens;
    }
}
