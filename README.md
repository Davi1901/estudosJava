# ☕ estudosJava

> Repositório pessoal de estudos em Java, com exemplos de fundamentos da linguagem, listas de exercícios e introdução à Programação Orientada a Objetos.

![Java](https://img.shields.io/badge/Java-17%2B-orange?style=flat-square&logo=openjdk)
![Status](https://img.shields.io/badge/Status-Em%20progresso-yellow?style=flat-square)

## Conteúdos

- Fundamentos: variáveis, tipos primitivos, operadores, condicionais, laços, métodos, arrays, matrizes e strings.
- Entrada de dados e utilitários: `Scanner`, `Random` e `ArrayList`.
- Exercícios práticos: condicionais, laços, arrays, buscas, calculadoras e pequenos programas de console.
- POO: classes, objetos, atributos, métodos, construtores e sobrecarga de construtores.

## Estrutura

| Pasta | Conteúdo |
|---|---|
| `src/fundamentos/` | Sintaxe da linguagem, variáveis, operadores, condicionais, loops, métodos, arrays e strings |
| `src/exercicios/` | Primeiros exercícios de lógica, condicionais, cálculos e entrada de dados |
| `src/exercicios2/` | Exercícios de condicionais e laços com temas de caixa, crédito e vendas |
| `src/exercicios3/` | Arrays, métodos, buscas e pequenos sistemas de console (login, banco, listas) |
| `src/exercicios4/` | Exercícios variados com arrays e laços (médias, vendas, recordes e matriz) |
| `src/exercicio5/` | Programas de console maiores: estoque, contas, notas e jogos |
| `src/programacaoPOO/` | Introdução a POO: classes, construtores, sobrecarga e exercícios de modelagem |

Em `src/programacaoPOO/fundamentos/` ficam os exemplos da introdução à POO. Em `fundamentos/exerciciosPOO/` ficam os exercícios de fixação, como conta bancária, cartão de crédito, empréstimo, financiamento e investimento.

## Como executar

O projeto não usa build tool; precisa apenas do JDK 17 ou superior.

Abra a pasta no IntelliJ IDEA e execute a classe desejada (a maioria tem `main`).

Pelo terminal, a partir da raiz do repositório:

```bash
javac -d out $(find src -name '*.java')
java -cp out programacaoPOO.fundamentos.Construtores
```

## Status

Em andamento. Conteúdo atual: fundamentos da linguagem, listas de exercícios e introdução à POO.
