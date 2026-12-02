# Programação Orientada a Objetos em Java

Repositório com exercícios práticos sobre classes, encapsulamento, estados e regras de negócio em Java. Todos os exercícios contam com um menu interativo no console para executar as operações e uma opção para encerrar o programa.

## Exercícios

### 1. Conta Bancária

Simulação de uma conta bancária com gerenciamento de saldo e cheque especial.

**Operações:**
* Consultar saldo
* Consultar cheque especial
* Depositar dinheiro
* Sacar dinheiro
* Pagar um boleto
* Verificar se a conta está usando cheque especial
  
**Regras de negócio:**
* A conta possui um limite de cheque especial somado ao saldo disponível.
* O valor do cheque especial é definido na criação da conta, conforme o depósito inicial:
  * Depósito de $\text{R}\$ 500,00$ ou menos: cheque especial de $\text{R}\$ 50,00$.
  * Depósito acima de $\text{R}\$ 500,00$: cheque especial equivalente a $50\%$ do valor depositado.
* Caso o cheque especial seja utilizado, assim que possível a conta cobra uma taxa de $20\%$ sobre o valor usado do cheque especial.

---

### 2. Controle de Funções de um Carro

Simulação do funcionamento de um carro com controle de ignição, velocidade, direção e marchas.

**Operações:**
* Ligar o carro
* Desligar o carro
* Acelerar
* Diminuir velocidade
* Virar para esquerda/direita
* Verificar velocidade
* Trocar a marcha

**Regras de negócio:**
* Ao ser criado, o carro inicia desligado, em ponto morto (marcha `0`) e com velocidade `0 km/h`.
* Com o carro desligado, nenhuma outra função pode ser executada.
* Acelerar incrementa `1 km/h` na velocidade (máximo de `120 km/h`).
* Diminuir velocidade decrementa `1 km/h` na velocidade (mínimo de `0 km/h`).
* O carro possui 6 marchas e não é permitido pular marchas.
* Limites de velocidade por marcha:
  * **Marcha 0 (ponto morto):** não permite acelerar
  * **1ª marcha:** `0 km/h` a `20 km/h`
  * **2ª marcha:** `21 km/h` a `40 km/h`
  * **3ª marcha:** `41 km/h` a `60 km/h`
  * **4ª marcha:** `61 km/h` a `80 km/h`
  * **5ª marcha:** `81 km/h` a `100 km/h`
  * **6ª marcha:** `101 km/h` a `120 km/h`
* O carro só pode ser desligado se estiver em ponto morto (marcha `0`) e com velocidade em `0 km/h`.
* O carro só pode virar para esquerda ou direita se a velocidade estiver entre `1 km/h` e `40 km/h`.

---

### 3. Máquina de Banho de Petshop

Simulação do controle operacional de uma máquina de banho para pets.

**Operações:**
* Dar banho no pet
* Abastecer com água
* Abastecer com shampoo
* Verificar nível de água
* Verificar nível de shampoo
* Verificar se há pet no banho
* Colocar pet na máquina
* Retirar pet da máquina
* Limpar máquina

**Regras de negócio:**
* A máquina permite apenas 1 pet por vez.
* Cada banho consome `10 litros` de água e `2 litros` de shampoo.
* Capacidade máxima da máquina: `30 litros` de água e `10 litros` de shampoo.
* Se o pet for retirado da máquina sem estar limpo, será obrigatório limpar a máquina antes de colocar outro pet.
* A limpeza da máquina consome `3 litros` de água e `1 litro` de shampoo.
* O abastecimento de água e de shampoo adiciona `2 litros` por acionamento.

## Conceitos Utilizados

* Programação Orientada a Objetos (classes, atributos, métodos e construtores)
* Encapsulamento e modificadores de acesso (`private`, `public`, getters)
* Gerenciamento de estado e validação de regras de negócio
* Menus interativos no console com laços de repetição (`do-while`, `while`) e estruturas condicionais (`switch`, `if-else`)
* Entrada e saída de dados via terminal (`Scanner` e `System.out`)
