package programacaoPOO.fundamentos.exercicioPOO2;

public class InvestimentoLci extends Investimento{
    int diasAplicados;
    int carenciaMinima;

    InvestimentoLci(String titular, double valorAplicado, int diasAplicados){
        super(titular, valorAplicado);
        this.diasAplicados = 90;
    }

    InvestimentoLci(String titular, double valorAplicado, int diasAplicados, int carenciaMinima){
        super(titular, valorAplicado);
        this.diasAplicados = diasAplicados;
        this.carenciaMinima = carenciaMinima;
    }

    void aplicarRendimento(){
        if (!this.resgatado && this.valorAplicado > 0){
            if (this.diasAplicados >= this.carenciaMinima){
                double porcentagemDias = this.valorAplicado * 0.10;
                this.valorAplicado += porcentagemDias;
            } else {
                System.out.println("Aviso: carência mínima não atingida");
            }
        }
    }

    void exibirCarencia(){
        System.out.println("Dias aplicados: " + this.diasAplicados);
        System.out.println("Carência mínima: " + this.carenciaMinima);
    }
}
