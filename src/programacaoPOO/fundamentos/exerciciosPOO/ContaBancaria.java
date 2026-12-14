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
        if (contaAtiva && valor > 0){
            System.out.println("Deposito feito!");
            saldo += valor;
        } else {
            System.out.println("ERRO! Operação cancelada.");
        }
    }

    void bloquearConta(){
        contaAtiva = false;
        System.out.println("Conta bloqueada por segurança!");
    }

    void desbloquearConta(){
        contaAtiva = true;
        System.out.println("Conta desbloqueada!");
    }

    void sacar(double valor){
        if (!contaAtiva){
            System.out.println("ERRO! Conta está bloqueada");
        } else if (valor > saldo){
            System.out.println("ERRO! Saldo insuficiente");
        } else if (valor <= 0){
            System.out.println("ERRO! Saque não pode ser menor ou igual a zero!");
        } else {
            System.out.println("Saque de R$" + valor + " realizado com sucesso!");
            saldo -= valor;
        }
    }
}
