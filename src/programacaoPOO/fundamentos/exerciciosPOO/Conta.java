package programacaoPOO.fundamentos.exerciciosPOO;

public class Conta {
    String titular;
    int numeroConta;
    double saldo;
    boolean ativa;

    Conta() {
        this.ativa = true;
    }

    void depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
        }
    }

    void exibirDados() {
        System.out.println("Titular: " + this.titular);
        System.out.println("Número da conta: " + this.numeroConta);
        System.out.printf("Saldo: R$%.2f\n", this.saldo);
        System.out.println("Está ativa: " + this.ativa);
    }
}
