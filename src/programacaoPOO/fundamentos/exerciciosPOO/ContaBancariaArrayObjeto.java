package programacaoPOO.fundamentos.exerciciosPOO;

public class ContaBancariaArrayObjeto {
    String titular;
    int numeroConta;
    double saldo;
    boolean ativa;


    ContaBancariaArrayObjeto() {
        this.titular = "Sem titular";
        this.numeroConta = 0;
        this.saldo = 0.0;
        this.ativa = false;
    }

    ContaBancariaArrayObjeto(String titular, int numeroConta) {
        this.titular = titular;
        this.numeroConta = numeroConta;
        this.saldo = 0.0;
        this.ativa = true;
    }

    ContaBancariaArrayObjeto(String titular, double saldo) {
        this.titular = titular;
        this.numeroConta = 1000;
        this.saldo = saldo;
        this.ativa = true;
    }

    ContaBancariaArrayObjeto(String titular, int numeroConta, double saldo) {
        this.titular = titular;
        this.numeroConta = numeroConta;
        this.saldo = saldo;
        this.ativa = true;
    }

    void exibirDados() {
        System.out.println("Titular: " + this.titular);
        System.out.println("Número da conta: " + this.numeroConta);
        System.out.printf("Saldo: R$%.2f\n", this.saldo);
        System.out.println("Está ativa: " + this.ativa);
    }

}
