package exercicios3;
import java.util.Scanner;

public class AlertaEstoque {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        boolean estaRodando = true;
        int qtdProdutos;

        while (estaRodando) {
            System.out.print("Quantos produtos você quer cadastrar: ");
            qtdProdutos = scanner.nextInt();
            scanner.nextLine();

            if (qtdProdutos <= 0) {
                System.out.println("ERRO! Quantidade não pode ser igual ou menor que zero.");
            } else {
                estaRodando = false;
                String[] produtos = new String[qtdProdutos];
                int[] quantidades = new int[qtdProdutos];

                for (int i = 0; i < qtdProdutos; i++) {
                    System.out.print("Qual o nome do produto: ");
                    produtos[i] = scanner.nextLine();
                    System.out.print("Qual a quantidade que tem em estoque: ");
                    quantidades[i] = scanner.nextInt();
                    scanner.nextLine();
                }

                int totalUnidades = 0;
                int estoqueNaoEmDia = 0;
                for (int i = 0; i < qtdProdutos; i++) {
                    totalUnidades += quantidades[i];

                    if (quantidades[i] < 5) {
                        System.out.printf("Estoque crítico: %s - quantidade %d\n", produtos[i], quantidades[i]);
                        estoqueNaoEmDia++;
                    }
                }
                if (estoqueNaoEmDia == 0) {
                    System.out.println("Estoque em dia!");
                }
                System.out.printf("Total geral de unidades em estoque: %d\n", totalUnidades);

            }
        }
        scanner.close();
    }
}
