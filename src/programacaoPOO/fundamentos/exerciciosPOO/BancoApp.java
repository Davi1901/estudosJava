package programacaoPOO.fundamentos.exerciciosPOO;

public class BancoApp {
    public static void main(String[] args){
        ContaBancaria conta1 = new ContaBancaria();
        ContaBancaria conta2 = new ContaBancaria();

        conta1.titular = "Davi Bitencourt da Rocha";
        conta1.numeroConta = "1901-1901";

        conta2.titular = "Raphinha";
        conta2.numeroConta = "2211-2026";


        conta1.depositar(500.0);
        conta2.bloquearConta();
        conta2.sacar(200.0);
        conta1.sacar(2000.0);
        conta1.sacar(300.0);


        conta1.exibirResumo();
        System.out.println("----------------------------");
        conta2.exibirResumo();


    }
}
