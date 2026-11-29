# Validação de Operação Bancária em Java

Repositório com a resolução de um desafio de lógica e fundamentos em Java para validação de códigos de operações bancárias.

## Desafio 1

No setor bancário, pequenas automações ajudam a evitar erros em tarefas repetitivas. Em uma agência, a equipe de atendimento recebe códigos de operação digitados por diferentes sistemas internos. Antes de seguir com o processamento, um programa simples deve verificar se o código informado representa uma operação válida para o caixa digital.

O programa deve ler uma única palavra e verificar se ela é exatamente igual a `DEPOSITO`, `SAQUE` ou `TRANSFERENCIA`. Se for igual a uma dessas opções, a operação deve ser considerada válida. Caso contrário, deve ser considerada inválida. A comparação deve respeitar exatamente os caracteres informados, incluindo letras maiúsculas e minúsculas (`deposito` e `DEPOSITO` devem ser tratados como valores diferentes).

## Entrada

A entrada contém uma única linha com uma string representando o código da operação bancária informado pelo sistema interno.

## Saída

Imprima `VALID` se a string for exatamente `DEPOSITO`, `SAQUE` ou `TRANSFERENCIA`. Caso contrário, imprima `INVALID`.

## Exemplos

| Entrada | Saída |
| :--- | :--- |
| `DEPOSITO` | `VALID` |
| `SAQUE` | `VALID` |
| `deposito` | `INVALID` |
| `PAGAMENTO` | `INVALID` |

## Conceitos Utilizados

* Leitura de entrada no console com `Scanner`
* Manipulação e comparação exata de `String` (`equals`, diferenciando maiúsculas e minúsculas)
* Estruturas condicionais (`if`, `else` ou `switch`)
* Operadores lógicos (`||`)

## Desafio 2

Em um banco digital, a equipe de atendimento está treinando novos desenvolvedores para automatizar verificações simples antes de liberar operações no sistema interno. Uma das primeiras tarefas é validar se um código de agência foi digitado corretamente pelos operadores.

O programa deve ler dois textos: o código informado pelo operador e o código esperado pelo sistema. Se os dois textos forem exatamente iguais, o programa deve indicar que a validação foi aprovada. Caso contrário, deve informar que houve erro de digitação. A comparação deve considerar todos os caracteres exatamente como foram recebidos, incluindo letras maiúsculas, minúsculas, números e símbolos, sem necessidade de tratar espaços extras fora do que foi lido como entrada.

## Entrada

A entrada contém duas linhas. A primeira linha possui o código informado pelo operador e a segunda linha possui o código esperado pelo sistema. Cada linha deve ser tratada como uma string completa.

## Saída

Exiba uma única linha. Se os códigos forem exatamente iguais, imprima `ACESSO LIBERADO`. Caso contrário, imprima `ACESSO NEGADO`.

## Exemplos

| Entrada | Saída |
| ----- | ----- |
| `AG123` / `AG123` | `ACESSO LIBERADO` |
| `AG123` / `AG124` | `ACESSO NEGADO` |
| `banco01` / `BANCO01` | `ACESSO NEGADO` |
| `#CX9` / `#CX9` | `ACESSO LIBERADO` |

## Conceitos Utilizados

* Leitura de linhas completas no console com `Scanner` (`nextLine`)

* Comparação exata de `String` com `equals` (diferenciando maiúsculas, minúsculas e símbolos)

* Estruturas condicionais (`if` e `else`)