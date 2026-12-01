package exercicios3;
import java.util.Scanner;

public class BuscaListaDinamica {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int qtdJogos;
        boolean estaRodando = true;
        boolean encontrado = false;


        while (estaRodando){
            System.out.print("Informe a quantidade de jogos que quer adicionar: ");
            qtdJogos = scanner.nextInt();
            scanner.nextLine();

            if (qtdJogos <= 0){
                System.out.println("ERRO! A quantidade não pode ser menor ou igual a 0");
            } else {
                estaRodando = false;
                String[] jogos = new String[qtdJogos];

                for (int i = 0; i < qtdJogos; i++) {
                    System.out.print("Digite o nome do jogo: ");
                    jogos[i] = scanner.nextLine();
                }

                System.out.print("Qual jogo você quer procurar: ");
                String busca = scanner.nextLine();
                for (int i = 0; i < qtdJogos; i++){
                    if (jogos[i].equalsIgnoreCase(busca)){
                        System.out.println("O jogo foi encontrado e está na posição: " + i);
                        encontrado = true;
                        break;
                    }

                    }
                if (!encontrado){
                    System.out.println("Item não encontrado.");
                }


            }
        }
        scanner.close();
    }
}
