package programacaoPOO.fundamentos.exerciciosPOO;

public class ContaBancaria {
    String titular = "Sem titular";
    String numeroConta = "0000-0";
    double saldo = 1000.0;
    boolean contaAtiva = true;

    void exibirResumo(){
        System.out.println("Titular: " + titular);
        System.out.println("Número da conta: " + numeroConta);
        System.out.println("Saldo atual: " + saldo);
        System.out.println("Está conta está ativa: " + contaAtiva);
    }

    void depositar(double valor){
        System.out.println("Deposito feito!");
        saldo += valor;
    }

    void bloquearConta(){
        contaAtiva = false;
        System.out.println("Conta bloqueada por segurança!");
    }

    void desbloquearConta(){
        contaAtiva = true;
        System.out.println("Conta desbloqueada!");
    }
}
