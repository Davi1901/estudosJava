package exercicio5;

import java.util.Random;
import java.util.Scanner;

public class SloteMachine {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        int saldo = 100;
        int aposta;
        int pagamento;
        String[] linha;
        String jogarNovamente;

        System.out.println("-----------------------------");
        System.out.println("Bem-vindos a slotes de java");
        System.out.println("Símbolos: 🍒 🍉 🍋 🔔 ⭐");
        System.out.println("-----------------------------");

        while(saldo > 0){
            System.out.println("Saldo atual: R$" + saldo);
            System.out.print("Digite sua aposta: ");
            aposta = scanner.nextInt();
            scanner.nextLine();

            if (aposta > saldo){
                System.out.println("Saldo indisponível!");
                continue;
            } else if (aposta <= 0){
                System.out.println("Aposta não pode ser menor ou igual a zero!");
                continue;
            } else {
                saldo -= aposta;

            }
            System.out.println("Rodando....");
            linha = girandoLinha();
            mostrarLinha(linha);
            pagamento = pegarPagamento(linha, aposta);

            if (pagamento > 0){
                System.out.printf("Você ganhou: R$%d\n", pagamento);
                saldo += pagamento;
            } else {
                System.out.println("Você perdeu essa rodada");
            }

            System.out.print("Você quer jogar novamente (S/N): ");
            jogarNovamente = scanner.nextLine().trim().toUpperCase();

            if (!jogarNovamente.equals("S")){
                break;
            }
        }
        System.out.println("Fim de jogo, seu saldo final é: R$" + saldo);

        scanner.close();

    }
    static String[] girandoLinha(){
        String[] simbolos = {"🍒",  "🍉",  "🍋",  "🔔",  "⭐"};
        String[] linha = new String[3];
        Random random = new Random();

        for (int i = 0; i < 3; i++){
            linha[i] = simbolos[random.nextInt(simbolos.length)];
        }
        return linha;
    }

    static void mostrarLinha(String[] linha){
        System.out.println("---------------");
        System.out.println(" " + String.join(" | ", linha));
        System.out.println("---------------");
    }

    static int pegarPagamento(String[] linha, int aposta){
        if (linha[0].equals(linha[1]) && linha[1].equals(linha[2])){
            return switch (linha[0]){
                case "🍒" -> aposta * 3;
                case "🍉" -> aposta * 4;
                case "🍋" -> aposta * 5;
                case "🔔" -> aposta * 10;
                case "⭐" -> aposta * 20;
                default -> 0;

            };
        } else if (linha[0].equals(linha[1])){
            return switch (linha[0]){
                case "🍒" -> aposta * 2;
                case "🍉" -> aposta * 3;
                case "🍋" -> aposta * 4;
                case "🔔" -> aposta * 5;
                case "⭐" -> aposta * 10;
                default -> 0;

            };
        } else if (linha[1].equals(linha[2])){
            return switch (linha[1]){
                case "🍒" -> aposta * 2;
                case "🍉" -> aposta * 3;
                case "🍋" -> aposta * 4;
                case "🔔" -> aposta * 5;
                case "⭐" -> aposta * 10;
                default -> 0;
            };
        }
        return 0;
    }

}
