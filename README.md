# Desafio Calculadora em Java

## Descrição do Projeto

Este projeto em Java implementa uma **calculadora interativa via terminal**. O programa lê dois números e um operador digitados pelo usuário e exibe o resultado da operação escolhida.

O objetivo é demonstrar o uso de leitura de dados com `Scanner`, operações aritméticas, operadores ternários encadeados e validações lógicas em Java — utilizando apenas os conceitos abordados no capítulo de fundamentos.

## Funcionalidades

*   **Leitura de entradas**: Lê dois números (`double`) e um símbolo de operação digitados pelo usuário no terminal.
*   **Operações suportadas**:
    *   `+` Adição
    *   `-` Subtração
    *   `*` Multiplicação
    *   `/` Divisão
    *   `%` Módulo (resto da divisão)
*   **Validação de divisão por zero**: Exibe mensagem de erro caso o usuário tente dividir por zero.
*   **Validação de operador inválido**: Exibe mensagem de erro caso o símbolo digitado não seja reconhecido.
*   **Exibição do resultado**: Mostra o resultado no formato `valor1 operação valor2 = resultado`, com duas casas decimais.

## Tecnologias Utilizadas

*   **Java**: Linguagem de programação principal.
*   **Scanner**: Classe utilizada para leitura de dados via terminal (`java.util.Scanner`).

## Estrutura do Código

O código é estruturado em uma classe `DesafioCalculadora` dentro do pacote `desafios`. O método `main` é dividido em três blocos:

*   **Entradas**: Leitura dos dois números e do operador via `Scanner`.
*   **Cálculo**: O resultado é calculado com operadores ternários encadeados (`? :`), sem uso de estruturas condicionais (`if/else` ou `switch`).
*   **Saída**: Exibição do resultado ou da mensagem de erro com `System.out.printf`.

## Exemplo de Saída

```
Digite o primeiro Número:
10
Digite o segundo Número:
4
Digite a operação (+, -, *, /, %):
*
Resultado: 10,00 * 4,00 = 40,00
```

```
Digite o primeiro Número:
8
Digite o segundo Número:
0
Digite a operação (+, -, *, /, %):
/
Erro: Divisão por zero!
```

```
Digite o primeiro Número:
5
Digite o segundo Número:
3
Digite a operação (+, -, *, /, %):
@
Erro: Operador Inválido
```

## Como Executar Localmente

Para executar este projeto, siga os passos abaixo:

1.  Certifique-se de ter o **Java Development Kit (JDK)** instalado em sua máquina.
2.  Clone o repositório para a sua máquina local:
    ```bash
    git clone https://github.com/vinioliveira-a/DesafioCalculadora.git
    ```
3.  Acesse a pasta do projeto:
    ```bash
    cd DesafioCalculadora
    ```
4.  Execute o programa e siga as instruções exibidas no terminal.

> 💡 **Dica**: O programa aceita números decimais. Dependendo da configuração regional da sua máquina, utilize vírgula (`,`) ou ponto (`.`) como separador decimal.