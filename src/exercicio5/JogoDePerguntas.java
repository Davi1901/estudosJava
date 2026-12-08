package exercicio5;

import java.util.Scanner;

public class JogoDePerguntas {
    public static void main(String[] args){
        String[] perguntas = {"Qual foi o ano que o Messi ganhou a primeira bola de ouro?",
                              "Qual ano o Messi ganhou a copa do mundo?",
                              "Quantas bola de ouro o Messi tem? ",
                              "Quantos clubes o Messi já jogou?",
                              "Quantos anos o Messi tem?"};

        String[][] opcoes = {{"1. 2009", "2. 2008", "3. 2010", "4. 2012"},
                             {"1. 2014", "2. 2018", "3. 2022", "4. 2026"},
                             {"1. 5", "2. 10", "3. 6", "4. 8"},
                             {"1. 2", "2. 4", "3. 3", "4. 1"},
                             {"1. 35", "2. 29", "3. 39", "4. 41"}};

        int[] resposta = {1, 3, 4, 3, 3};
        int pontuacao = 0;
        int chute;

        Scanner scanner = new Scanner(System.in);

        System.out.println("-----------------------------");
        System.out.println("Bem-vindo ao quiz do Messi");
        System.out.println("-----------------------------");

        for (int i = 0; i < perguntas.length; i++){
            System.out.println(perguntas[i]);

            for (String opcao : opcoes[i]){
                System.out.println(opcao);
            }
            System.out.print("Digite sua resposta: ");
            chute = scanner.nextInt();


            if (chute == resposta[i]){
                System.out.println("CORRETO!");
                pontuacao++;
            } else {
                System.out.println("ERRADO!");
            }
        }
        System.out.printf("Você acertou: %d de %d questões.", pontuacao, perguntas.length);

        scanner.close();
    }
}
