package programacaoPOO.fundamentos.exercicioSobrescrita;

public class Conta {
    String titular;
    double saldo;
    boolean ativa;
    static int totalContas = 0;
    static double volumeDebitado = 0.0;

    Conta(String titular, double saldo) {
        this.titular = titular;
        if (saldo <= 0) {
            this.saldo = 0.0;
        } else {
            this.saldo = saldo;
        }
        this.ativa = true;
        totalContas++;
    }

    void sacar(double valor) {
        if (this.ativa && valor > 0 && valor <= this.saldo) {
            this.saldo -= valor;
            volumeDebitado += valor;
            System.out.printf("Saque realizado: R$%.2f\n", valor);
        } else {
            System.out.println("Saque negado");
        }
    }

    void bloquear() {
        this.ativa = false;
    }

    void exibirExtrato() {
        System.out.println("Titular: " + this.titular);
        System.out.printf("Saldo: R$%.2f\n", this.saldo);
        System.out.println("Está ativa: " + this.ativa);
    }

    static void exibirRelatorioGeral() {
        System.out.println("--- RELATÓRIO GERAL DO BANCO ---");
        System.out.println("Total de contas criadas: " + totalContas);
        System.out.printf("Volume Debitado: R$%.2f\n", volumeDebitado);
        System.out.println("=========================================");
    }
}
