package programacaoPOO.fundamentos.exerciciosPOO;

public class ContaApp {
    public static void main(String[] args) {
        ContaCorrente contaCorrente = new ContaCorrente("Davi", 2001, 1000.0, 500.0);
        ContaPoupanca contaPoupanca = new ContaPoupanca("Raphinha", 2002, 2000.0, 0.05);

        contaCorrente.depositar(300.0);
        contaCorrente.exibirDados();
        contaCorrente.exibirLimite();
        System.out.println("---------------------------------");

        contaPoupanca.depositar(500.0);
        contaPoupanca.aplicarRendimento();
        contaPoupanca.exibirDados();

    }
}
