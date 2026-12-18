package programacaoPOO.fundamentos.exerciciosPOO;

public class ContaBancariaCheque {
    String titular;
    String numeroConta;
    double saldo;
    double chequeEspecial;
    boolean ativo;

    ContaBancariaCheque(String titular, String numeroConta, double chequeEspecial){
        this.titular = titular;
        this.numeroConta = numeroConta;
        this.chequeEspecial = chequeEspecial;
        this.saldo = 0.0;
        this.ativo = true;
    }

    void depositar(double valor){
        if (ativo && valor > 0){
            saldo += valor;
            System.out.printf("Deposito de R$%.2f realizado na conta de %s\n", valor, titular);
        } else if(!ativo){
            System.out.println("Deposito negado, conta bloqueada!");
        } else {
            System.out.println("Valor inválido");
        }
    }

    void sacar(double valor){
        double disponivel = saldo + chequeEspecial;
        if (ativo && valor <= disponivel && valor > 0){
            saldo -= valor;
            System.out.printf("Saque de R$%.2f realizado na conta de %s\n", valor, titular);
        } else if (!ativo){
            System.out.printf("Saque negado para %s: conta bloqueada\n", titular);
        } else if (valor <= 0){
            System.out.printf("Saque negado para %s: valor inválido.\n", titular);
        } else {
            System.out.printf("Saque negado para %s: saldo e cheque especial insuficientes.\n", titular);
        }
    }

    void bloquear(){
       if (ativo){
           ativo = false;
           System.out.printf("Conta de %s bloqueada!\n", titular);
       } else {
           System.out.printf("A conta de %s já está bloqueada!\n", titular);
       }
    }

    void exibirResumo(){
        System.out.println("Titular: " + titular);
        System.out.println("Número da conta: " + numeroConta);
        System.out.println("Saldo total: " + saldo);
        System.out.println("Cheque especial: " + chequeEspecial);
        System.out.println("Disponível para saque: " + (chequeEspecial + saldo));
        System.out.println("Conta está ativa: " + ativo);
    }
}
