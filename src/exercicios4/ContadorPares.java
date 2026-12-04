package exercicios4;

public class ContadorPares {
    public static void main(String[] args){
        System.out.printf("Total de pares: %d\n", contarPares("Sequência: ", 2, 10, 3));

    }
    static int contarPares(String titulo, int... numeros){
        System.out.printf("Analisando: %s\n", titulo);

        if (numeros.length == 0){
            return 0;
        }
        int qtdPares = 0;
        for (int numero : numeros){
            if (numero % 2 == 0){
                qtdPares++;
            }
        }
        return qtdPares;
    }
}
