package programacaoPOO.fundamentos.exerciciosPOO;

public class FinanciamentoApp {
    public static void main(String[] args){
        Financiamento financiamento1 = new Financiamento("Davi", "PS5", 5000.0, 500.0, 8);
        Financiamento financiamento2 = new Financiamento("Dexter Morgan", "Lancha Slice of Life", 100000.0, 20000.0, 10);

        financiamento1.pagarParcelas(3);
        financiamento1.pagarParcelas(-2);
        financiamento1.pagarParcelas(6);
        financiamento1.pagarParcelas(5);
        financiamento1.pagarParcelas(1);
        financiamento1.exibirResumo();

        System.out.println("---------------------------");

        financiamento2.pagarParcelas(2);
        financiamento2.quitarTudo();
        financiamento2.quitarTudo();
        financiamento2.exibirResumo();

    }
}
