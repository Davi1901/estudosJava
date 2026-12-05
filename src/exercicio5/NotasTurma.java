package exercicio5;

public class NotasTurma {
    public static void main(String[] args){
        double[][] notas = {{10, 5, 7.5},
                            {8.5, 4.5, 5},
                            {6.9, 6, 7}};

        double somaTotal = 0;
        int notasBoas = 0;

        for (double[] fileiraNota : notas){
            for (double nota : fileiraNota){
                somaTotal += nota;
                if (nota >= 7){
                    notasBoas++;
                }
            }
        }
        System.out.printf("Soma total: %.1f\n", somaTotal);
        System.out.printf("Quantidade notas boas: %d\n", notasBoas);

    }
}
