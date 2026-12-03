package fundamentos;

public class VarArgs {
    public static void main(String[] args){
        System.out.printf("Média: %.1f", media());
    }
    static double media(double... numeros){
        double soma = 0;

        if (numeros.length == 0){
            return 0;
        }

        for (double numero: numeros){
            soma += numero;
        }
        return soma / numeros.length;
    }
}
