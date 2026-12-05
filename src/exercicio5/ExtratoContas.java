package exercicio5;

public class ExtratoContas {
    public static void main(String[] args){
        double[][] contas = {{150.50, -100.00, 250.50}, {-500, -210.00, 250.99}, {100, 150, -199.50}};
        System.out.printf("Saldo consolidado: %.2f\n", calcularSaldoTotalAgencia(contas));
        System.out.printf("Média: %.2f\n", analisarConta("Davi", contas[0]));
        System.out.printf("%.2f\n", analisarConta("Raphinha"));
    }
    static double calcularSaldoTotalAgencia(double[][] movimentacoes){
        double soma = 0;

        if (movimentacoes.length == 0){
            return 0;
        }

        for (double[] valor : movimentacoes){
            for (double valorMovi : valor){
                soma += valorMovi;
            }
        }
        return soma;
    }

    static double analisarConta(String titular, double... transacoes){
        System.out.printf("Nome do titular: %s\n", titular);

        if (transacoes.length == 0){
            return 0;
        }
        double soma = 0;

        for (double cadaTransacao : transacoes){
            soma += cadaTransacao;
        }
        return soma / transacoes.length;
    }
}
