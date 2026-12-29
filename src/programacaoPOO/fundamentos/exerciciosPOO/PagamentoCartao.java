package programacaoPOO.fundamentos.exerciciosPOO;

public class PagamentoCartao extends Pagamento {
    int parcelas;

    PagamentoCartao(String pagador, double valor) {
        super(pagador, valor);
        this.parcelas = 1;
    }

    PagamentoCartao(String pagador, double valor, int parcelas) {
        super(pagador, valor);
        this.parcelas = parcelas;
    }

    void exibirParcelamento() {
        double valorParcelas = this.valor / this.parcelas;
        System.out.printf("Parcelamento: %dx R$%.2f\n", this.parcelas, valorParcelas);
    }
}
