package programacaoPOO.fundamentos.exerciciosPOO;

public class ContaCorrente extends Conta {
    double limiteChequeEspecial;

    ContaCorrente(String titular, int numeroConta, double saldo, double limiteChequeEspecial) {
        this.titular = titular;
        this.numeroConta = numeroConta;
        this.saldo = saldo;
        this.limiteChequeEspecial = limiteChequeEspecial;
    }

    void exibirLimite() {
        System.out.printf("Limite do cheque especial: R$%.2f\n", this.limiteChequeEspecial);
    }
}
