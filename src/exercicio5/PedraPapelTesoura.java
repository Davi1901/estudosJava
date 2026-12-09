package exercicio5;
import java.util.Random;
import java.util.Scanner;

public class PedraPapelTesoura {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        String[] escolhas = {"pedra", "papel", "tesoura"};
        String escolhaUsuario;
        String escolhaComputador;
        String querJogar = "sim";

        do {
            System.out.print("Digite sua escolha (papel, pedra, tesoura):");
            escolhaUsuario = scanner.nextLine().trim().toLowerCase();

            if (!escolhaUsuario.equals("pedra") && !escolhaUsuario.equals("tesoura") && !escolhaUsuario.equals("papel")){
                System.out.println("Escolha inválida!");
                continue;
            }


            escolhaComputador = escolhas[random.nextInt(3)];
            System.out.println("Computador escolheu: " + escolhaComputador);

            if (escolhaUsuario.equals(escolhaComputador)){
                System.out.println("Empate!");
            } else if((escolhaUsuario.equals("pedra") && escolhaComputador.equals("tesoura")) || (escolhaUsuario.equals("tesoura") && escolhaComputador.equals("papel")) || (escolhaUsuario.equals("papel") && escolhaComputador.equals("pedra"))){
                System.out.println("Você ganhou!");
            } else {
                System.out.println("Você perdeu!");
            }
            System.out.print("Quer jogar novamente? (sim/não)");
            querJogar = scanner.nextLine().trim().toLowerCase();
        }while(querJogar.equals("sim"));

        System.out.println("Muito obrigado por jogar 😊");



    }

}
