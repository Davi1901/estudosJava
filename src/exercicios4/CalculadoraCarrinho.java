package exercicios4;

public class CalculadoraCarrinho {
    public static void main(String[] args){
        System.out.printf("R$%.2f\n", somarCarrinho(59.90, 120.00, 35.50, 19.90));
        System.out.printf("R$%.2f\n", somarCarrinho(249.90));
        System.out.printf("R$%.2f\n", somarCarrinho());
    }
    static double somarCarrinho(double... precos){
        if (precos.length == 0){
            return 0;
        }

        double soma = 0;
        for (double preco : precos){
            soma += preco;
        }
        return soma;
    }
}
