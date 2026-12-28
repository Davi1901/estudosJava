package programacaoPOO.fundamentos.exerciciosPOO;

public class PagamentoBoleto extends Pagamento {
    int diasAtrasado;

    PagamentoBoleto(String pagador, double valor) {
        this.pagador = pagador;
        this.valor = valor;
        this.diasAtrasado = 0;
    }

    PagamentoBoleto(String pagador, double valor, int diasAtrasado) {
        this.pagador = pagador;
        this.valor = valor;
        this.diasAtrasado = diasAtrasado;
    }

    void aplicarMulta() {
        if (this.diasAtrasado > 0) {
            double valorMulta = (this.valor * 0.02) + (this.diasAtrasado * 1.50);
            this.valor += valorMulta;
        }
    }
}
