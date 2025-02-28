package org.example;

import entities.Actions;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Actions actions = new Actions();

        System.out.println("Números: " + actions.a + " e " + actions.b);

        System.out.println("Soma: ");
        System.out.println(actions.sum(3, 4));

        System.out.println("Subtração: ");
        System.out.println(actions.minus(3, 4));

        System.out.println("Divisão: ");
        System.out.println(actions.divi(3, 4));

        System.out.println("Multiplicação: ");
        System.out.println(actions.mult(3, 4));

        if (actions.a < actions.b) {
            System.out.println(actions.maiorMenor());
        }

    }
}