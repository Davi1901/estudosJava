package exercicios4;

public class MenorTempoVolta {
    public static void main(String[] args){
        System.out.printf("Melhor volta: %.2f\n", registrarMelhorVolta("Ayrton Senna", 72.45,71.80, 73.10, 71.35));
        double[] voltasTreino = {74.20, 73.50, 72.95};
        System.out.printf("Melhor volta: %.2f\n", registrarMelhorVolta("Schumaccer", voltasTreino));
        System.out.printf("Melhor volta: %.2f\n", registrarMelhorVolta("Hamilton"));
    }
    static double registrarMelhorVolta(String piloto, double... tempos){
        System.out.printf("Piloto: %s\n", piloto);

        if (tempos.length == 0){
            return 0;
        }

        double melhorTempo = tempos[0];
        for (double tempo : tempos){
            if (tempo < melhorTempo){
                melhorTempo = tempo;
            }
        }
        return melhorTempo;
    }
}
