package exercicios3;
import java.util.Scanner;

public class PainelNotasTurma {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        int qtdNotas;
        boolean estaRodando = true;

        while(estaRodando){
            System.out.print("Quantas notas você quer lançar: ");
            qtdNotas = scanner.nextInt();
            scanner.nextLine();

            if (qtdNotas <= 0){
                System.out.println("ERRO! Quantidade não pode ser menor ou igual a zero.");
            } else {
                estaRodando = false;
                double[] notas = new double[qtdNotas];

                for (int i = 0; i < qtdNotas; i++){
                    System.out.print("Digite suas notas aqui: ");
                    notas[i] = scanner.nextDouble();
                }
                double maior = notas[0];
                double menor = notas[0];
                int aprovados = 0;
                for (int i = 0; i < qtdNotas; i++){

                    if (notas[i] > maior){
                        maior = notas[i];
                    }

                    if (notas[i] < menor){
                        menor = notas[i];
                    }

                    if (notas[i] >= 7){
                        aprovados++;
                    }
                }
                System.out.println("Maior nota: " + maior);
                System.out.println("Menor nota: " + menor);
                System.out.println("Total de alunos aprovados: " + aprovados);
            }
        }
        scanner.close();
    }
}
