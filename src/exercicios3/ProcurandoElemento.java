package exercicios3;
import java.util.Scanner;

public class ProcurandoElemento {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        int[] numeros = {1,9,2,8,3,5,4};
        String[] frutas = {"Manga", "Goiaba", "Maca"};
        boolean frutaEncontrada = false;
        boolean numeroEncontrado = false;

        System.out.print("Digite a fruta que você quer achar: ");
        String alvo = scanner.nextLine();

        System.out.print("Digite o número que quer encontrar: ");
        int alvoNum = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < frutas.length; i++){
            if (frutas[i].equalsIgnoreCase(alvo)){
                System.out.printf("%s foi encontrada no index: %d\n", frutas[i], i);
                frutaEncontrada = true;
                break;
            }
        }

        for (int i = 0; i < numeros.length; i++){
            if (numeros[i] == alvoNum){
                System.out.printf("%d foi encontrado no index: %d\n", numeros[i], i);
                numeroEncontrado = true;
                break;
            }
        }

        if (!frutaEncontrada){
            System.out.println("Fruta não encontrada no array.");
        }

        if (!numeroEncontrado){
            System.out.println("Número não encontrado no array.");
        }
        scanner.close();
    }
}
