package programacaoPOO.fundamentos.exercicioSobrescrita;

public class ContaCorrente extends Conta {
    double taxaSaque;

    ContaCorrente(String titular, double saldo) {
        super(titular, saldo);
        this.taxaSaque = 5.0;
    }

    ContaCorrente(String titular, double saldo, double taxaSaque) {
        super(titular, saldo);
        this.taxaSaque = taxaSaque;
    }

    @Override
    void sacar(double valor) {
        double valorReal = valor + this.taxaSaque;
        if (this.ativa && valor > 0 && valorReal <= this.saldo) {
            this.saldo -= valorReal;
            volumeDebitado += valorReal;
            System.out.printf("Saque corrente: R$%.2f (taxa: R$%.2f)\n", valor, this.taxaSaque);

        } else {
            System.out.println("Saque negado");
        }
    }

    @Override
    void exibirExtrato() {
        super.exibirExtrato();
        System.out.printf("Taxa de Saque: R$%.2f\n", this.taxaSaque);
    }

}
