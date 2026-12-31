package programacaoPOO.fundamentos.exercicioPOO2;

public class CarteiraApp {
    public static void main(String[] args) {
        Investimento.exibirRelatorioGeral();

        InvestimentoCdb investimentoCdb1 = new InvestimentoCdb("Davi", 2000.0, 10);
        InvestimentoCdb investimentoCdb2 = new InvestimentoCdb("Gavi", 1000.0, 5, 0.02);
        InvestimentoLci investimentoLci1 = new InvestimentoLci("Maria LaGuerta", 1500.0, 120);
        InvestimentoLci investimentoLci2 = new InvestimentoLci("Rita Morgan", -500.0, 120, 60);
        InvestimentoLci investimentoLci3 = new InvestimentoLci("Fermín", 1000.0, 45, 90);

        investimentoCdb1.aplicarRendimentoLiquido();
        investimentoCdb1.resgatar();
        investimentoCdb1.aplicarRendimentoLiquido();
        investimentoCdb1.exibirResumoInvestimento();
        investimentoCdb1.exibirPrazo();
        System.out.println("------------------------------");

        investimentoCdb2.aplicarRendimentoLiquido();
        investimentoCdb2.resgatar();
        investimentoCdb2.resgatar();
        investimentoCdb2.exibirResumoInvestimento();
        investimentoCdb2.exibirPrazo();
        System.out.println("------------------------------");

        investimentoLci1.aplicarRendimento();
        investimentoLci1.resgatar();
        investimentoLci1.exibirResumoInvestimento();
        investimentoLci1.exibirCarencia();
        System.out.println("------------------------------");


        investimentoLci2.aplicarRendimento();
        investimentoLci2.resgatar();
        investimentoLci2.exibirResumoInvestimento();
        investimentoLci2.exibirCarencia();
        System.out.println("------------------------------");


        investimentoLci3.aplicarRendimento();
        investimentoLci3.exibirResumoInvestimento();
        investimentoLci3.exibirCarencia();
        System.out.println("------------------------------");

        Investimento.exibirRelatorioGeral();


    }
}
