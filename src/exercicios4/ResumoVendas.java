package exercicios4;

public class ResumoVendas {
    public static void main(String[] args){
        System.out.printf("Soma: R$%.2f\n", calcularVendas("Davi", 200.00, 150.00, 50.00, 100.00));
        double[] vendasTarde = {150.00, 89.90, 210.50};
        System.out.printf("Soma: R$%.2f\n", calcularVendas("Raphinha", vendasTarde));
        System.out.printf("Soma: R$%.2f\n", calcularVendas("Messi"));
    }
    static double calcularVendas(String vendedor, double... vendas){
        System.out.printf("Nome do vendedor: %s\n", vendedor);

        if (vendas.length == 0){
            return 0;
        }
        double soma = 0;
        for (double venda: vendas){
            soma += venda;
        }
        return soma;
    }
}
