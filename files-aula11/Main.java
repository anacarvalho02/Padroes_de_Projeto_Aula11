package com.quadrinhos;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=".repeat(45));
        System.out.println("    BEM-VINDO A LOJA DE QUADRINHOS!");
        System.out.println("      SISTEMA DE CAIXAS ASSINATURA");
        System.out.println("=".repeat(45));
        System.out.println();
        System.out.println("  Niveis disponiveis:");
        System.out.println("  1 - Bronze  (3 itens)");
        System.out.println("  2 - Prata   (5 itens)");
        System.out.println("  3 - Ouro    (7 itens)");
        System.out.println("  4 - Platina (10 itens)");
        System.out.println();

        NivelCliente nivelEscolhido = null;

        while (nivelEscolhido == null) {
            System.out.print("  Informe o nivel do cliente (1-4): ");
            String entrada = scanner.nextLine().trim();

            switch (entrada) {
                case "1" -> nivelEscolhido = NivelCliente.BRONZE;
                case "2" -> nivelEscolhido = NivelCliente.PRATA;
                case "3" -> nivelEscolhido = NivelCliente.OURO;
                case "4" -> nivelEscolhido = NivelCliente.PLATINA;
                default -> System.out.println("  Opcao invalida. Digite um numero entre 1 e 4.");
            }
        }

        System.out.println();
        CaixaAssinatura caixa = new CaixaAssinatura(nivelEscolhido);
        caixa.exibirCaixa();

        System.out.println();
        System.out.print("  Deseja gerar uma nova caixa? (s/n): ");

        while (scanner.nextLine().trim().equalsIgnoreCase("s")) {
            System.out.println();
            CaixaAssinatura novaCaixa = new CaixaAssinatura(nivelEscolhido);
            novaCaixa.exibirCaixa();
            System.out.println();
            System.out.print("  Deseja gerar uma nova caixa? (s/n): ");
        }

        System.out.println();
        System.out.println("  Obrigado por usar o sistema! Ate mais!");
        System.out.println("=".repeat(45));
        scanner.close();
    }
}
