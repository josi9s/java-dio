package modulo1;/* 3. Escreva um código que receba a base e a altura de um retângulo,
 * calcule sua área e exiba na tela.
 */

import java.util.Scanner;

public class Atividade03 {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);

        System.out.print("Base do retângulo: ");
        var base = scanner.nextInt();

        System.out.print("Altura do retângulo: ");
        var altura = scanner.nextInt();

        System.out.printf("Área do retângulo: %s.\n", base*altura);

    }
}
