package exercicios4;

public class RecordePartidas {
    public static void main(String[] args){
        System.out.println(maiorPontuacao("Raphinha", 18, 26));
        System.out.println(maiorPontuacao("Lewandowski", 22, 36));
    }
    static int maiorPontuacao(String jogador, int... pontos){
        System.out.println("Jogador: " + jogador);

        if (pontos.length == 0){
            return 0;
        }

        int recorde = pontos[0];

        for (int ponto : pontos){
            if (ponto > recorde){
                recorde = ponto;
            }
        }
        return recorde;
    }
}
