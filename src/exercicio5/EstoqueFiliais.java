package exercicio5;

public class EstoqueFiliais {
    public static void main(String[] args){
        int[][] estoqueTecidos = {{12, 45, 30}, {8, 62, 19}, {50, 27, 41}};
        System.out.printf("Maior estoque: %d unidades\n", encontrarMaiorEstoque("Tecidos", estoqueTecidos));
        System.out.printf("Maior estoque: %d unidades\n", encontrarMaiorEstoque("Estoque vazio", new int[0][0]));
    }
    static int encontrarMaiorEstoque(String categoria, int[][] quantidades){
        System.out.printf("Categoria: %s\n", categoria);

        if (quantidades.length == 0){
            return 0;
        }

        int maior = quantidades[0][0];

        for (int[] quantidadeFileira : quantidades){
            for (int quantidade : quantidadeFileira){
                if (quantidade > maior){
                    maior = quantidade;
                }
            }
        }
        return maior;
    }

}
