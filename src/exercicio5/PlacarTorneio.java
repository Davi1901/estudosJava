package exercicio5;

public class PlacarTorneio {
    public static void main(String[] args){
        int[][] gols = {{3,1,4,2}, {0,2,1,1}, {2,2,3,0}};
        System.out.printf("Total geral: %d\n", somarTotalGols(gols));
        System.out.printf("Média: %.2f\n", calcularMediaTime("Barcelona", gols[0]));
        System.out.printf("%.2f\n", calcularMediaTime("Real Madrid"));
    }
    static int somarTotalGols(int[][] tabela){
        int soma = 0;
        for (int[] qtdGols : tabela){
            for (int gols : qtdGols){
                soma += gols;
            }
        }
        return soma;
    }

    static double calcularMediaTime(String time, int... partidas){
        System.out.printf("Time: %s\n", time);

        if (partidas.length == 0){
            return 0;
        }
        double soma = 0;
        for (int partida : partidas){
            soma += partida;
        }
        return soma / partidas.length;
    }
}
