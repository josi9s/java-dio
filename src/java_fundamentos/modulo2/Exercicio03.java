package java_fundamentos.modulo2;

import java.util.Scanner;

public class Exercicio03 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String escolha;
        int num1;
        int num2;

        System.out.print("Digite um número inteiro: ");
        num1 = scanner.nextInt();

        do { // repete o laço até o número
            System.out.print("Digite outro número inteiro maior: ");
            num2 = scanner.nextInt();

            if (num2 <= num1) System.out.printf("%n%d não é maior que %d. TENTE NOVAMENTE. %n", num2, num1);

        } while (num2 <= num1);
        
        do {
            System.out.print("Escolha entre par e impar: ");
            escolha = scanner.next().trim().toLowerCase();

            if (!(escolha.equals("par")) && !(escolha.equals("impar"))) {
                System.out.printf("%nValor diferente de par ou impar. TENTE NOVAMENTE. %n");
            }

        } while (!(escolha.equals("par")) && !(escolha.equals("impar")));

        if (escolha.equals("par")) {
            System.out.printf("%nPares entre %d e %d:%n", num2, num1);
            for (int i = num2 ; i >= num1; i--){
                if (i % 2 == 0) {
                    System.out.println(i);
                }
            }

        } else if (escolha.equals("impar")) {
            System.out.printf("Impares entre %d e %d:%n", num2, num1);
            for (int i = num2 ; i >= num1; i--){
                if (i % 2 != 0) {
                    System.out.println(i);
                }
            }

        }


    }

}
