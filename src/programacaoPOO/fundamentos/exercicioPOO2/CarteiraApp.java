package programacaoPOO.fundamentos.exercicioPOO2;

public class CarteiraApp {
    public static void main(String[] args){
        Investimento.exibirRelatatorioGeral();

        InvestimentoCdb investimentoCdb1 = new InvestimentoCdb("Davi", 2000.0, 10);

        investimentoCdb1.aplicarRendimentoLiquido();
    }
}
