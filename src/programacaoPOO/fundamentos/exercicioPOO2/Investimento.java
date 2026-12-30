package programacaoPOO.fundamentos.exercicioPOO2;

import com.sun.security.jgss.GSSUtil;

public class Investimento {
    String titular;
    double valorAplicado;
    boolean resgatado;
    static  int totalInvestimento = 0;
    static double volumeResgatado = 0.0;

    Investimento(String titular, double valorAplicado){
        this.titular = titular;
        if (valorAplicado < 0){
            this.valorAplicado = 0.0;
        } else {
            this.valorAplicado = valorAplicado;
        }
        this.resgatado = false;
        totalInvestimento++;
    }

    void resgatar(){
        if (!this.resgatado && this.valorAplicado > 0){
            this.resgatado = true;
            volumeResgatado += this.valorAplicado;
        }
    }

    void exibirResumoInvestimento(){
        System.out.println("Titular: " + this.titular);
        System.out.printf("Valor aplicado: R$%.2f", this.valorAplicado);
        System.out.println("resgatado: " + this.resgatado);
    }

    static void exibirRelatatorioGeral(){
        System.out.println("--- RELATÓRIO DE INVESTIMENTOS ---");
        System.out.println("Total de Investimentos: " + totalInvestimento);
        System.out.printf("Volume Resgatado: R$%.2f\n", volumeResgatado);
        System.out.println("============================");
    }
}
