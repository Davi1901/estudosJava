package programacaoPOO.fundamentos.exerciciosPOO;

public class InvestimentoApp {
    public static void main(String[] args){
        Investimento investimento1 = new Investimento("Davi", "Reserva de Emergencia", 1000.0, 200.0, 5.0);
        Investimento investimento2 = new Investimento("Lamine Yamal", "CDB Liquidez Diaria", 5000.0, 2000.0, 10.0);


        investimento1.aplicar(500);
        investimento1.aplicar(-100.0);
        investimento1.resgatar(800.0);
        investimento1.resgatar(100.0);
        investimento1.aplicar(450.0);
        investimento1.aplicar(100.0);
        investimento1.exibirResumo();
        System.out.println("----------------");

        investimento2.aplicar(1000.0);
        investimento2.resgatar(0.0);
        investimento2.encerrarComRendimento();
        investimento2.aplicar(500.0);
        investimento2.resgatar(100.0);
        investimento2.encerrarComRendimento();
        investimento2.exibirResumo();
    }
}
