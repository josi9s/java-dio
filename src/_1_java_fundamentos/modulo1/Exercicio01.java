package _1_java_fundamentos.modulo1;

import java.time.Year;
import java.util.Scanner;

public class Exercicio01 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite um nome: ");

        String nome = scanner.next();
        System.out.print("Digite seu ano de nascimento (em números): ");

        int anoNasc = scanner.nextInt();
        int idade = Year.now().getValue() - anoNasc;

        System.out.printf("Olá %s, você tem %d anos.%n", nome, idade);
    }
}