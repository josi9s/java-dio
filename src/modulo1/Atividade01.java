package modulo1;/* 1. Escreva um código que receba o nome e o ano de nascimento de alguém e imprime ele na
 * tela a seguinte mensagem: "Olá 'Fulano' você tem 'X' anos."
 */

import java.time.Year;
import java.util.Scanner;

public class Atividade01 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite um nome: ");

        String nome = scanner.next();
        System.out.print("Digite seu ano de nascimento (em números): ");

        int anoNasc = scanner.nextInt();
        int idade = Year.now().getValue() - anoNasc;

        System.out.printf("Olá %s, você tem %s anos.\n", nome, idade);
    }
}