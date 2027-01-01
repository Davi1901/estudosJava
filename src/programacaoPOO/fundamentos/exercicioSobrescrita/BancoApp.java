package programacaoPOO.fundamentos.exercicioSobrescrita;

public class BancoApp {
    public static void main(String[] args) {
        Conta.exibirRelatorioGeral();

        ContaBasica contaBasica1 = new ContaBasica("Davi", 1000.0);
        ContaCorrente contaCorrente1 = new ContaCorrente("Lamine Yamal", 500.0);
        ContaCorrente contaCorrente2 = new ContaCorrente("Dexter Morgan", 100.0, 10.0);
        ContaPoupanca contaPoupanca1 = new ContaPoupanca("Lewandowski", 800.0);
        ContaPoupanca contaPoupanca2 = new ContaPoupanca("Debra Morgan", -200, 300.0);


        contaBasica1.sacar(250.0);
        contaBasica1.bloquear();
        contaBasica1.sacar(100.0);
        contaBasica1.exibirExtrato();
        System.out.println("--------------------------------");

        contaCorrente1.sacar(200.0);
        contaCorrente1.sacar(295.0);
        contaCorrente1.exibirExtrato();
        System.out.println("--------------------------------");

        contaCorrente2.sacar(-50.0);
        contaCorrente2.sacar(90.0);
        contaCorrente2.exibirExtrato();
        System.out.println("--------------------------------");

        contaPoupanca1.sacar(600.0);
        contaPoupanca1.sacar(400.0);
        contaPoupanca1.exibirExtrato();
        System.out.println("--------------------------------");

        contaPoupanca2.sacar(100.0);
        contaPoupanca2.exibirExtrato();
        System.out.println("--------------------------------");

        Conta.exibirRelatorioGeral();


    }
}
