package programacaoPOO.fundamentos.exercicioPOO2;

public class InvestimentoLci extends Investimento {
    int diasAplicados;
    int carenciaMinima;

    InvestimentoLci(String titular, double valorAplicado, int diasAplicados) {
        super(titular, valorAplicado);
        this.diasAplicados = diasAplicados;
        this.carenciaMinima = 90;
    }

    InvestimentoLci(String titular, double valorAplicado, int diasAplicados, int carenciaMinima) {
        super(titular, valorAplicado);
        this.diasAplicados = diasAplicados;
        this.carenciaMinima = carenciaMinima;
    }

    void aplicarRendimento() {
        if (!this.resgatado && this.valorAplicado > 0) {
            if (this.diasAplicados >= this.carenciaMinima) {
                double rendimento = this.valorAplicado * 0.10;
                this.valorAplicado += rendimento;
            } else {
                System.out.println("Aviso: carência mínima não atingida");
            }
        }
    }

    void exibirCarencia() {
        System.out.println("Dias aplicados: " + this.diasAplicados + " | " + "Carência mínima: " + this.carenciaMinima + " dias");
    }
}
