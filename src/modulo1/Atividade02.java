package modulo1;/* 2. Escreva um código que receba o tamanho do lado de um quadrado,
 * calcule sua área e exiba na tela
 */

import java.util.Scanner;

public class Atividade02 {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);

        System.out.print("Lado do quadrado: ");
        var lado = scanner.nextInt();

        System.out.printf("Área do quadrado: %s.\n", lado*lado);

    }
}
