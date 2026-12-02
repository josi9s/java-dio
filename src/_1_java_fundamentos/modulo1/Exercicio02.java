package _1_java_fundamentos.modulo1;

import java.util.Scanner;

public class Exercicio02 {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);

        System.out.print("Lado do quadrado: ");
        var lado = scanner.nextInt();

        System.out.printf("Área do quadrado: %d.%n", lado*lado);

    }
}
