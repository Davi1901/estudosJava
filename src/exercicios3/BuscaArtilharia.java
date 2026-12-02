package exercicios3;
import java.util.Scanner;

public class BuscaArtilharia {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        int qtdJogadores;
        boolean estaRodando = true;
        boolean encontrado = false;

        while(estaRodando){
            System.out.print("Quantos jogadores você quer adicionar: ");
            qtdJogadores = scanner.nextInt();
            scanner.nextLine();
            if (qtdJogadores <= 0){
                System.out.println("ERRO! Quantidade não pode ser menor ou igual a zero.");
            } else {
                estaRodando = false;
                String[] jogadores = new String[qtdJogadores];
                int[] gols = new int[qtdJogadores];

                for (int i = 0; i < qtdJogadores; i++){
                    System.out.print("Digite o nome dos jogadores: ");
                    jogadores[i] = scanner.nextLine();
                    System.out.print("Quantos gols esse jogador marcou: ");
                    gols[i] = scanner.nextInt();
                    scanner.nextLine();
                }
                System.out.print("Qual jogador você quer achar: ");
                String busca = scanner.nextLine();

                for (int i = 0; i < qtdJogadores; i++){
                    if (jogadores[i].equalsIgnoreCase(busca)){
                        System.out.printf("Jogador: %s - tem %d gols\n", jogadores[i], gols[i]);
                        encontrado = true;
                        break;
                    }
                }
                if (!encontrado){
                    System.out.println("Jogador não encontrado!");
                }
            }
        }
        scanner.close();
    }
}
