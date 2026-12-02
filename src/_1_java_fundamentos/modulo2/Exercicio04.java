package _1_java_fundamentos.modulo2;

import java.util.Scanner;

public class Exercicio04 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num1;
        int num2;
        
        do {
            System.out.print("Digite um número inicial (diferente de 0): ");
            num1 = scanner.nextInt();

            if (num1 == 0) {
                System.out.printf("Tente um valor diferente de zero.%n%n");
            }
        } while (num1 == 0);

        int resto;

        do{
            System.out.printf("Digite um número para dividir por %d: ", num1);
            num2 = scanner.nextInt();

            if (num2 < num1) {
                System.out.println("Número menor que o inicial. Tente novamente!");
                resto = 0;
                continue;
            }

            int resultado = num2 / num1;
            resto = num2 % num1;

            System.out.printf("%d / %d = %d, com resto = %d%n%n", num2, num1, resultado, resto);
        } while (resto == 0);
    }
}
