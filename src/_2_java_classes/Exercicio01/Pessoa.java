package _2_java_classes.Exercicio01;

public class Pessoa {
    private String nome;
    private double carteira;

    public Pessoa(String nome, double carteira) {
        this.nome = nome;
        this.carteira = carteira;
    }

    public double getCarteira() {
        return carteira;
    }

    public void retirarCarteira(double carteira) {
        this.carteira -= carteira;
    }

    public void adicionarCarteira(double carteira) {
        this.carteira += carteira;
    }


    @Override
    public String toString() {
        return "------------------ USUÁRIO ------------------\n" +nome.toUpperCase()+
                "\nCARTEIRA: " +carteira;
    }
}
