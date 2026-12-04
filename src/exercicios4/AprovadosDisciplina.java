package exercicios4;

public class AprovadosDisciplina {
    public static void main(String[] args){
        System.out.printf("Total aprovados: %d\n", contarAprovados("Programação JAVA", 5.5, 8.5, 9.0, 10.0, 5.5));
        double[] notasBancoDados = {5.5, 8.0, 9.5, 4.0, 6.0};
        System.out.printf("Total aprovados: %d\n", contarAprovados("Banco de Dados", 6.0, notasBancoDados));
    }
    static int contarAprovados(String disciplina, double notaCorte, double... notas){
        System.out.printf("Disciplina: %s | Corte: %.1f\n", disciplina, notaCorte);

        if (notas.length == 0){
            return 0;
        }

        int qtdNotas = 0;
        for (double nota : notas){
            if (nota >= notaCorte){
                qtdNotas++;
            }
        }
        return qtdNotas;
    }
}
