package programacaoPOO.fundamentos.exerciciosPOO;

public class ContaPoupanca extends Conta {
    double taxaRendimento;


    ContaPoupanca(String titular, int numeroConta, double saldo, double taxaRendimento) {
        this.titular = titular;
        this.numeroConta = numeroConta;
        this.saldo = saldo;
        this.taxaRendimento = taxaRendimento;
    }

    void aplicarRendimento() {
        double valorRendimento = this.saldo * taxaRendimento;
        saldo += valorRendimento;

    }
}
