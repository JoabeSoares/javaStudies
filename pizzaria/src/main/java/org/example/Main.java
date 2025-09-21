package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Let's try to make a pizza!\n");

        Scanner scanner = new Scanner(System.in);
        System.out.println("Olá, bem vindo(a) a pizzaria do Jow.\nQual o seu nome?");
        String client = scanner.nextLine();

        System.out.println("Quantos sabores de pizza você quer pedir, " + client + "?");
        int quantFlavours = scanner.nextInt();

        String[] flavours = new String[quantFlavours];

        for (int i = 0; i < quantFlavours; i++) {
            System.out.println("Pizza " + (i + 1) + ": Deseja 1 sabor ou 2 sabores? (Digite '1' ou '2')");
            String numSabores;
            do {
                numSabores = scanner.nextLine().trim();
                if (!numSabores.equals("1") && !numSabores.equals("2")) {
                    System.out.println("Entrada inválida. Digite '1' para 1 sabor ou '2' para 2 sabores.");
                }
            } while (!numSabores.equals("1") && !numSabores.equals("2"));

            if (numSabores.equals("1")) {
                // Captura um sabor
                System.out.println("Digite o sabor da pizza " + (i + 1) + ": (ex: Marguerita, Carne de Sol, Quatro Queijos...)");
                String sabor = scanner.nextLine().trim();
                while (sabor.isEmpty()) {
                    System.out.println("Sabor não pode ser vazio. Digite o sabor da pizza " + (i + 1) + ":");
                    sabor = scanner.nextLine().trim();
                }
                flavours[i] = sabor;
            } else {
                // Captura dois sabores
                System.out.println("Digite o primeiro sabor da pizza " + (i + 1) + ": (ex: Marguerita, Carne de Sol...)");
                String sabor1 = scanner.nextLine().trim();
                while (sabor1.isEmpty()) {
                    System.out.println("Sabor não pode ser vazio. Digite o primeiro sabor da pizza " + (i + 1) + ":");
                    sabor1 = scanner.nextLine().trim();
                }

                System.out.println("Digite o segundo sabor da pizza " + (i + 1) + ": (ex: Marguerita, Carne de Sol...)");
                String sabor2 = scanner.nextLine().trim();
                while (sabor2.isEmpty()) {
                    System.out.println("Sabor não pode ser vazio. Digite o segundo sabor da pizza " + (i + 1) + ":");
                    sabor2 = scanner.nextLine().trim();
                }

                flavours[i] = "Meia " + sabor1 + " / Meia " + sabor2;
            }
        }

        // Exibe uma confirmação do pedido
        System.out.println("\nPedido confirmado para " + client + ":");
        for (int i = 0; i < flavours.length; i++) {
            System.out.println("- Pizza " + (i + 1) + ": " + flavours[i]);
        }

        // Fecha o scanner
        scanner.close();

        System.out.println("Obrigado por pedir conosco! Seu pedido será preparado em breve.");
    }
}