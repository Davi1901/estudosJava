package exercicios3;
import java.util.Scanner;

public class CatalogoJogos {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        boolean estaRodando = true;
        int qtdJogos;

        while(estaRodando){
            System.out.print("Quantos jogos você quer adicionar: ");
            qtdJogos = scanner.nextInt();
            scanner.nextLine();

            if (qtdJogos <= 0){
                System.out.println("ERRO! Quantidade não pode ser igual ou menor que zero.");
            } else {
                estaRodando = false;
                String[] nomes = new String[qtdJogos];
                double[] precos = new double[qtdJogos];

                for (int i = 0; i < qtdJogos; i++){
                    System.out.print("Digite o nome do jogo:");
                    nomes[i] = scanner.nextLine();
                    System.out.print("Qual o valor do jogo: ");
                    precos[i] = scanner.nextDouble();
                    scanner.nextLine();
                }

                double maisCaro = precos[0];
                String jogoMaisCaro = nomes[0];

                for (int i = 0; i < qtdJogos; i++){
                    System.out.printf("%s - %.2f\n", nomes[i], precos[i]);

                    if (precos[i] > maisCaro){
                        maisCaro = precos[i];
                        jogoMaisCaro = nomes[i];
                    }
                }
                System.out.printf("Jogo mais caro: %s - R$%.2f\n", jogoMaisCaro, maisCaro);
            }
        }
        scanner.close();
    }
}
