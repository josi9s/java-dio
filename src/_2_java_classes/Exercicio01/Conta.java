package _2_java_classes.Exercicio01;

public class Conta {
    private double saldo;
    private double limiteChequeEspecial;
    private double chequeEmUso;
    private double fatura;

    // Regras do construtor
    public Conta(double saldo) {
        this.saldo = saldo;

        if (saldo <= 500) {
            limiteChequeEspecial = 50;
        } else if (saldo > 500) {
            limiteChequeEspecial = (saldo / 2);
        }

        this.chequeEmUso = 0;
        this.fatura = 0;

    }

    // Consultar saldo
    public double getSaldo() {
        return saldo;
    }

    // Consultar cheque
    public double getLimiteChequeEspecial() {
        return limiteChequeEspecial;
    }

    // reduz limite cheque especial
    public void utilizarLimiteChequeEspecial(double valorCheque) {
        this.limiteChequeEspecial -= valorCheque;
    }

    //
    public void setLimiteChequeEspecial(double limiteChequeEspecial) {
        this.limiteChequeEspecial = limiteChequeEspecial;
    }

    public void setChequeEmUso(double chequeEmUso) {
        this.chequeEmUso += chequeEmUso;
    }

    public void zeraChequeEmUso() {
        this.chequeEmUso = 0;
    }

    // Consultar cheque em uso
    public double getChequeEmUso() {
        return chequeEmUso;
    }

    // setar fatura
    public void atualizarFatura() {
        this.fatura = chequeEmUso * 1.2;
    }

    public double getFatura() {
        return fatura;
    }

    // Depositar dinheiro
    public void depositar(double valor) {
        this.saldo += valor;
    }

    // Retirar dinheiro
    public void retirar(double valor) {
        this.saldo -= valor;
    }

    @Override
    public String toString() {
        return "SALDO BANCO: R$" +saldo+
                "\nLIMITE DE CHEQUE ESPECIAL: R$" +limiteChequeEspecial+
                "\nCHEQUE EM USO: R$" + chequeEmUso+ "\n"+
                "\fFATURA: R$" + fatura;
    }
}
