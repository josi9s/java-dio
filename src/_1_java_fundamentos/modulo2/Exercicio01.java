package _1_java_fundamentos.modulo2;

import java.util.Scanner;

public class Exercicio01 {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);

        System.out.print("Informe um número: ");

        var num = scanner.nextInt();

        System.out.println("%nTabuada do " + num);
        System.out.println("-------------------");

        for (int i = 1; i <= 10 ; i++) {
            System.out.printf("%d x %d = %d%n", num, i, (num*i));
        };

        System.out.println("-------------------");

    }
}
