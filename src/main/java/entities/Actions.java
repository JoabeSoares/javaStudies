package entities;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Actions {
    Scanner scanner = new Scanner(System.in);

    public List<Integer> numbersList = new ArrayList<>();

    public int a = 3;
    public int b = 4;

    public List<Integer> maiorMenor() {
        numbersList.add(a);
        numbersList.add(b);
        if (a > b) {
            System.out.println(a + " é maior do que " + b);
        } else {
            System.out.println(a + " é menor do que " + b);
        }
//        Collections.sort(numbersList, Collections.reverseOrder());
        return numbersList;
    }

    public int sum(int i, int i1) {
        return a + b;
    };

    public int minus(int i, int i1) {
        return a - b;
    };

    public int mult(int i, int i1) {
        return a * b;
    };

    public double divi(int i, int i1) {
        return (double) a / b;
    };
}
