    package _2_java_classes.Exercicio01;

    import java.util.Scanner;

    public class Main {
        public static void main(String[] args) {
            var scanner = new Scanner(System.in);

            System.out.println("---------------------------------------------");

            System.out.print("Digite seu nome: ");
            var nomePessoa = scanner.nextLine();
            double carteira;

            do {
                System.out.print("Dinheiro na carteira (Ex: 100.00): ");
                carteira = scanner.nextDouble();

                if (carteira < 0) {
                    System.out.printf("Valor da carteira não pode ser negativo.%n%n");
                } else if (carteira == 0) {
                    System.out.printf("Valor da carteira não pode ser zero.%n%n");

                } else {
                    break;
                }

            } while (true);

            Pessoa pessoa = new Pessoa(nomePessoa, carteira);

            double depositoInicial;

            do {
                System.out.print("Escolha o valor do depósito inicial da sua conta: ");
                depositoInicial = scanner.nextDouble();


                if (depositoInicial < 0) {
                    System.out.printf("---------------------------------------------%n");
                    System.out.printf("Depósito inicial não pode ser negativo.%n");
                    System.out.printf("---------------------------------------------%n");
                } else if (depositoInicial > pessoa.getCarteira()) {
                    System.out.printf("---------------------------------------------%n");
                    System.out.printf("Depósito inicial pode ser igual ou inferior ao valor da carteira.%n%nCARTEIRA: R$%.2f%n",
                            pessoa.getCarteira());
                    System.out.printf("---------------------------------------------%n");
                } else {
                    pessoa.retirarCarteira(depositoInicial);
                    break;
                }

            } while (true);

            Conta minhaconta = new Conta(depositoInicial);

            System.out.println(pessoa);
            System.out.println(minhaconta);

            int escolhaMenu;

            do{
                Menu.menuInterface();
                escolhaMenu = scanner.nextInt();
                switch (escolhaMenu) {
                    case 1:
                        System.out.println("------------------ SALDO --------------------");
                        System.out.printf("CARTEIRA: R$%.2f%n",pessoa.getCarteira());
                        System.out.printf("SALDO BANCO: R$%.2f%n",minhaconta.getSaldo());

                        break;

                    case 2:
                        System.out.println("--------------- LIMITE CHEQUE ---------------");
                        System.out.printf("LIMITE CHEQUE ESPECIAL: R$%.2f%n", minhaconta.getLimiteChequeEspecial());
                        System.out.printf("CHEQUE EM USO: R$%.2f%n", minhaconta.getChequeEmUso());
                        System.out.printf("FATURA: R$%.2f%n", minhaconta.getFatura());
                        break;

                    case 3:
                        System.out.println("---------------- DEPOSITO -------------------");
                        System.out.println("[ 1 ] Inserir valor a depositar");
                        System.out.printf("[ 0 ] Voltar%n%n");
                        System.out.printf("CARTEIRA: R$%.2f%n", pessoa.getCarteira());
                        System.out.printf("SALDO BANCO: R$%.2f%n", minhaconta.getSaldo());
                        System.out.printf("---------------------------------------------%n");

                        int escolhaDeposito = scanner.nextInt();
                        double valorDeposito;

                        switch (escolhaDeposito) {
                            case 1:
                                do {
                                    System.out.printf("---------------------------------------------%n");
                                    System.out.print("Digite o valor que você deseja depositar (Ex.: 100.00): ");
                                    valorDeposito = scanner.nextDouble();

                                    if (valorDeposito < 0) {
                                        System.out.printf("Valor do depósito não pode ser negativo!%n");
                                    } else if (valorDeposito == 0) {
                                        break;
                                    }  else if (valorDeposito > pessoa.getCarteira()) {
                                        System.out.printf("Valor do depósito maior que saldo da carteira. Tente novamente.%n%nCARTEIRA: R$%.2f%n",
                                                pessoa.getCarteira());
                                    } else {
                                        pessoa.retirarCarteira(valorDeposito);
                                        minhaconta.depositar(valorDeposito);
                                        System.out.printf("---------------------------------------------%n");
                                        System.out.printf("Depósito de R$%.2f efetuado com sucesso! %n%nCARTEIRA: R$%.2f %nSALDO BANCO: R$%.2f%n",
                                                valorDeposito, pessoa.getCarteira(), minhaconta.getSaldo());
                                        break;
                                    }

                                } while (true);
                                break;
                            case 0:
                                break;

                        }
                        break;

                    case 4:
                        System.out.println("----------------- SAQUE ---------------------");
                        System.out.println("[ 1 ] Inserir valor a sacar");
                        System.out.printf("[ 0 ] Voltar%n%n");
                        System.out.printf("CARTEIRA: R$%.2f%n", pessoa.getCarteira());
                        System.out.printf("SALDO BANCO: R$%.2f%n", minhaconta.getSaldo());
                        System.out.printf("LIMITE CHEQUE ESPECIAL: R$%.2f", minhaconta.getLimiteChequeEspecial());
                        System.out.printf("%n---------------------------------------------%n");

                        int escolhaSaque = scanner.nextInt();
                        double valorSaque;

                        switch (escolhaSaque) {
                            case 1:
                                do {
                                    System.out.printf("---------------------------------------------%n");
                                    System.out.print("Digite o valor que você deseja sacar (Ex.: 100.00): ");
                                    valorSaque = scanner.nextDouble();

                                    if (valorSaque == 0){
                                        break;
                                    }
                                    else if (valorSaque < 0) {  // se o valor for negativo
                                        System.out.printf("---------------------------------------------%n");
                                        System.out.printf("Você não pode sacar valor negativo." +
                                                " Tente novamente com outro valor. %n%nCARTEIRA: R$%.2f %nSALDO BANCO: R$%.2f%n",
                                                pessoa.getCarteira(), minhaconta.getSaldo());

                                    } else if (valorSaque > minhaconta.getSaldo()) { // se o valor do saque for acima do saldo
                                        System.out.printf("---------------------------------------------%n");
                                        System.out.printf("Valor do saque maior que saldo do banco.%n");

                                        // se o valor for acima do saldo mas tiver cheque disponivel
                                        if (minhaconta.getSaldo() + minhaconta.getLimiteChequeEspecial() >= valorSaque) {
                                            System.out.printf("Você tem R$%.2f disponível de CHEQUE ESPECIAL, deseja utilizá-lo para completar o saque?%n%n",
                                                    minhaconta.getLimiteChequeEspecial());
                                            System.out.printf("[1] Sim %n[0] Não%n");
                                            System.out.printf("---------------------------------------------%n");

                                            var escolhaCheque = scanner.nextInt();

                                            switch (escolhaCheque) {
                                                case 1:
                                                    double novoLimiteCheque = (minhaconta.getSaldo() + minhaconta.getLimiteChequeEspecial()) - valorSaque;

                                                    minhaconta.setChequeEmUso(minhaconta.getLimiteChequeEspecial() - novoLimiteCheque);
                                                    minhaconta.utilizarLimiteChequeEspecial(minhaconta.getLimiteChequeEspecial() - novoLimiteCheque);
                                                    pessoa.adicionarCarteira(valorSaque);
                                                    minhaconta.retirar(minhaconta.getSaldo());

                                                    minhaconta.atualizarFatura();

                                                    System.out.printf("---------------------------------------------%n");
                                                    System.out.printf("Saque de R$%.2f efetuado com sucesso! %n%nCARTEIRA: R$%.2f %nSALDO BANCO: R$%.2f%nLIMITE CHEQUE ESPECIAL: R$%.2f%n",
                                                            valorSaque, pessoa.getCarteira(), minhaconta.getSaldo(), minhaconta.getLimiteChequeEspecial());
                                                    break;

                                                case 0:
                                                    break;

                                            }
                                            break;
                                        } else {
                                                System.out.printf("Saldo e limite insuficientes para realizar o saque. %n%nSALDO BANCO: R$%.2f%nLIMITE CHEQUE ESPECIAL: R$%.2f%n",
                                                        minhaconta.getSaldo(), minhaconta.getLimiteChequeEspecial());
                                        }

                                    } else { // se o saldo for valido
                                        minhaconta.retirar(valorSaque);
                                        pessoa.adicionarCarteira(valorSaque);

                                        System.out.printf("---------------------------------------------%n");
                                        System.out.printf("Saque de R$%.2f efetuado com sucesso! %n%nCARTEIRA: R$%.2f %nSALDO BANCO: R$%.2f%nLIMITE CHEQUE ESPECIAL: R$%.2f%n",
                                                valorSaque, pessoa.getCarteira(), minhaconta.getSaldo(), minhaconta.getLimiteChequeEspecial());
                                        break;
                                    }

                                } while (true);

                                break;

                            case 0:
                                break;

                        } break;

                case 5:
                    System.out.println("----------------- BOLETO --------------------");
                    System.out.println("[ 1 ] Pagar fatura");
                    System.out.printf("[ 0 ] Voltar%n%n");
                    System.out.printf("FATURA: R$%.2f%n", minhaconta.getFatura());
                    System.out.printf("CARTEIRA: R$%.2f%n", pessoa.getCarteira());
                    System.out.printf("SALDO BANCO: R$%.2f%n", minhaconta.getSaldo());
                    System.out.printf("---------------------------------------------%n");

                    int escolhaBoleto = scanner.nextInt();
                    switch (escolhaBoleto) {
                        case 1:
                            do {
                                if (minhaconta.getFatura() == 0) {
                                    System.out.printf("---------------------------------------------%n");
                                    System.out.println("Não existe fatura a ser paga no momento.");
                                    break;
                                } else if (minhaconta.getFatura() > minhaconta.getSaldo()){
                                    System.out.printf("---------------------------------------------%n");
                                    System.out.printf("Não há saldo suficiente na conta para pagar a fatura.%n%n");
                                    System.out.printf("FATURA: R$%.2f%n", minhaconta.getFatura());
                                    break;
                                } else {
                                    System.out.printf("---------------------------------------------%n");

                                    System.out.printf("A fatura no valor de R$%.2f foi paga! Limite disponível liberado.%n%n", minhaconta.getFatura());
                                    minhaconta.retirar(minhaconta.getFatura());
                                    minhaconta.setLimiteChequeEspecial(minhaconta.getChequeEmUso() + minhaconta.getLimiteChequeEspecial());
                                    minhaconta.zeraChequeEmUso();
                                    minhaconta.atualizarFatura();

                                    System.out.printf("FATURA: R$%.2f%n", minhaconta.getFatura());
                                    System.out.printf("SALDO BANCO: R$%.2f%n", minhaconta.getSaldo());
                                    System.out.printf("LIMITE CHEQUE ESPECIAL: R$%.2f%n", minhaconta.getLimiteChequeEspecial());
                                    break;
                                }
                            } while (true);

                        case 0:
                            break;
                    }
                break;
                    case 6:
                        System.out.printf("------------- USO DE CHEQUE ----------------%n");

                        var usoDeCheque = minhaconta.getChequeEmUso() > 0 ? "SIM" : "NÃO";
                        System.out.println("CHEQUE EM USO: " +usoDeCheque);
                        System.out.println("VALOR UTILIZADO: R$" + minhaconta.getChequeEmUso());
                    break;
            }
        } while(escolhaMenu != 0);
    }
}

