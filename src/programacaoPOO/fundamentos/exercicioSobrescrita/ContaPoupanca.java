package programacaoPOO.fundamentos.exercicioSobrescrita;

public class ContaPoupanca extends Conta {
    double limitePorSaque;

    ContaPoupanca(String titular, double saldo) {
        super(titular, saldo);
        this.limitePorSaque = 500.0;
    }

    ContaPoupanca(String titular, double saldo, double limitePorSaque) {
        super(titular, saldo);
        this.limitePorSaque = limitePorSaque;
    }

    @Override
    void sacar(double valor) {
        if (!this.ativa || valor <= 0) {
            System.out.println("Saque negado");
        } else if (valor > this.limitePorSaque) {
            System.out.printf("Saque negado: acima do limite de R$%.2f\n", this.limitePorSaque);
        } else {
            super.sacar(valor);
        }
    }

    @Override
    void exibirExtrato() {
        super.exibirExtrato();
        System.out.printf("Limite Por Saque: R$%.2f\n", this.limitePorSaque);
    }
}
