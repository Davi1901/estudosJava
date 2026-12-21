package programacaoPOO.fundamentos.exerciciosPOO;

public class Financiamento {
    String cliente;
    String bem;
    double valorBem;
    double entrada;
    int totalParcela;
    double valorFinanciado;
    double valorParcela;
    int parcelasPagas;
    boolean quitado;

    Financiamento(String cliente, String bem, double valorBem, double entrada, int totalParcela) {
        this.cliente = cliente;
        this.bem = bem;
        this.valorBem = valorBem;
        this.entrada = entrada;
        this.totalParcela = totalParcela;
        this.valorFinanciado = this.valorBem - this.entrada;
        this.valorParcela = this.valorFinanciado / totalParcela;
        this.parcelasPagas = 0;
        this.quitado = false;
    }

    void pagarParcelas(int quantidade) {
        int parcelasRestante = this.totalParcela - parcelasPagas;

        if (!this.quitado && quantidade > 0 && quantidade <= parcelasRestante) {
            this.parcelasPagas += quantidade;
            double valorPago = this.valorParcela * quantidade;
            System.out.printf("Pagamento de %d parcela(s) (R$%.2f) confirmado para %s!\n", quantidade, valorPago, this.cliente);

            if (this.parcelasPagas == this.totalParcela) {
                this.quitado = true;
                System.out.printf("Financiamento do %s de %s quitado!\n", this.bem, this.cliente);
            }
        } else if (this.quitado) {
            System.out.printf("Pagamento negado para %s: financiamento já quitado\n", this.cliente);
        } else if (quantidade <= 0) {
            System.out.printf("Pagamento negado para %s: quantidade de parcelas inválida\n", this.cliente);
        } else {
            System.out.printf("Pagamento negado para %s: restam apenas %d parcelas\n", this.cliente, parcelasRestante);
        }
    }

    void quitarTudo() {
        if (!quitado) {
            int parcelasRestante = this.totalParcela - this.parcelasPagas;
            double valorSemDesconto = parcelasRestante * this.valorParcela;
            double desconto = valorSemDesconto * 0.10;
            double valorFinal = valorSemDesconto - desconto;
            this.quitado = true;
            this.parcelasPagas = this.totalParcela;
            System.out.printf("Quitação antecipada do %s de %s confirmada!\n", this.bem, this.cliente);
            System.out.printf("Valor pago: R$%.2f (economia de R$%.2f).\n", valorFinal, desconto);
        } else {
            System.out.printf("Pagamento negado para %s: financiamento já quitado\n", this.cliente);
        }
    }

    void exibirResumo() {
        int parcelasRestantes = this.totalParcela - this.parcelasPagas;
        double saldoDevedor = parcelasRestantes * this.valorParcela;
        System.out.println("Cliente: " + this.cliente);
        System.out.println("Bem: " + this.bem);
        System.out.println("Valor do bem: " + this.valorBem);
        System.out.println("Valor da entrada: " + this.entrada);
        System.out.println("Valor financiado: " + this.valorFinanciado);
        System.out.println("Valor parcela: " + this.valorParcela);
        System.out.println("Parcelas pagas: " + this.parcelasPagas + " de " + this.totalParcela);
        System.out.println("Parcelas restantes: " + parcelasRestantes);
        System.out.println("Saldo devedor: " + saldoDevedor);
        System.out.println("Está quitado: " + this.quitado);

    }
}
