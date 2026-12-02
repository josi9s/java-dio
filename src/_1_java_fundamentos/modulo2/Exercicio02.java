package _1_java_fundamentos.modulo2;

import java.util.Scanner;

public class Exercicio02 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe sua altura em m (Ex: 1.8): ");
        double altura = scanner.nextDouble();

        System.out.print("Informe seu peso em Kg (Ex: 81.4): ");
        double peso = scanner.nextDouble();

        double imc = peso / (altura*altura);

        String classificacao;

        if (imc <= 18.5) {
            classificacao = "Abaixo do peso";
        } else if (imc < 25) {
            classificacao = "Peso ideal";
        } else if (imc < 30) {
            classificacao = "Levemente acima do peso";
        } else if (imc < 35) {
            classificacao = "Obesidade Grau I";
        } else if (imc < 40) {
            classificacao = "Obesidade Grau II (Severa)";
        } else {
            classificacao = "Obesidade III (Mórbida)";
        }

        System.out.printf("\nClassificação de IMC: %s\n", classificacao);

    }
}
