package programacaoPOO.fundamentos.exerciciosPOO;

public class ContaAppCheque {
    public static void main(String[] args){
        ContaBancariaCheque contaBancariaCheque1 = new ContaBancariaCheque("Davi", "1901-4", 500.0);
        ContaBancariaCheque contaBancariaCheque2 = new ContaBancariaCheque("Raphinha", "0011-6", 2000.0);

        contaBancariaCheque1.depositar(1000.0);
        contaBancariaCheque1.sacar(1200.0);
        contaBancariaCheque1.sacar(400.0);
        contaBancariaCheque1.depositar(350.0);
        contaBancariaCheque1.exibirResumo();
        System.out.println("-------------------");

        contaBancariaCheque2.depositar(3000.0);
        contaBancariaCheque2.bloquear();
        contaBancariaCheque2.bloquear();
        contaBancariaCheque2.sacar(500.0);
        contaBancariaCheque2.exibirResumo();
    }
}
