package exercicios4;

public class MediaAluno {
    public static void main(String[] args){
        System.out.printf("Média: %.1f\n", calcularMedia("Davi", 8.5, 6, 9));
        double[] notasSemestre = {7.5, 8.0, 9.5};
        System.out.printf("Média: %.1f\n", calcularMedia("Raphinha", notasSemestre));
        System.out.printf("Média: %.1f\n", calcularMedia("Arthur"));
    }
    static double calcularMedia(String aluno, double... notas){
        System.out.printf("Nome do aluno: %s\n", aluno);

        if (notas.length == 0){
            return 0;
        }
        double soma = 0;
        for (double nota : notas){
            soma += nota;
        }
        return soma / notas.length;
    }
}
