package programacaoPOO.fundamentos.exercicioPOO2;

public class InvestimentoCdb extends Investimento{
    int meses;
    double taxaMensal;

    InvestimentoCdb(String titular, double valorAplicado, int meses){
        super(titular, valorAplicado);
        this.meses = meses;
        this.taxaMensal = 0.01;
    }

    InvestimentoCdb(String titular, double valorAplicado, int meses, double taxaMensal){
        super(titular, valorAplicado);
        this.meses = meses;
        this.taxaMensal = taxaMensal;
    }

    void aplicarRendimentoLiquido(){
        if (!this.resgatado && this.valorAplicado > 0){
            double rendimentoBruto = this.valorAplicado * this.taxaMensal * this.meses;
            double imposto = 0.15;
            rendimentoBruto *= imposto;
            double rendimentoLiquido = rendimentoBruto - imposto;
            this.valorAplicado += rendimentoLiquido;

        }

    }

    void exibirPrazo(){
        System.out.println("Quantidade de meses: " + this.meses);
    }

}
