package _1_java_fundamentos.modulo1;

import java.util.Scanner;

public class Exercicio04 {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);

        System.out.print("Nome da primeira pessoa: ");
        var nome1 = scanner.next();

        System.out.print("Idade da primeira pessoa: ");
        var idade1 = scanner.nextInt();

        System.out.print("\nNome da segunda pessoa: ");
        var nome2 = scanner.next();

        System.out.print("Idade da segunda pessoa: ");
        var idade2 = scanner.nextInt();

        int diferenca;
        if (idade2 > idade1) diferenca = idade2 - idade1;
        else diferenca = idade1 - idade2;

        System.out.printf("%nDiferença de idade entre %s e %s: %d.%n", nome1, nome2, diferenca);

    }
}
