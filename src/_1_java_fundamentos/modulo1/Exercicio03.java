package _1_java_fundamentos.modulo1;

import java.util.Scanner;

public class Exercicio03 {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);

        System.out.print("Base do retângulo: ");
        var base = scanner.nextInt();

        System.out.print("Altura do retângulo: ");
        var altura = scanner.nextInt();

        System.out.printf("Área do retângulo: %d.%n", base*altura);

    }
}
