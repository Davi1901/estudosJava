package programacaoPOO.fundamentos.exerciciosPOO;

public class Emprestimo {
    String cliente;
    double valorTotal;
    int totalParcelas;
    double valorParcela;

    int parcelasPagas;
    boolean quitado;

    Emprestimo(String cliente, double valorTotal, int totalParcelas) {
        this.cliente = cliente;
        this.valorTotal = valorTotal;
        this.totalParcelas = totalParcelas;
        this.valorParcela = this.valorTotal / this.totalParcelas;
        this.parcelasPagas = 0;
        this.quitado = false;
    }

    void pagarParcelas(int quantidade) {
        int parcelasRestantes = this.totalParcelas - this.parcelasPagas;

        if (!this.quitado && quantidade > 0 && quantidade <= parcelasRestantes) {
            this.parcelasPagas += quantidade;
            double valorPago = quantidade * this.valorParcela;
            System.out.printf("Pagamento de %d parcela(s) (R$%.2f) confirmado para %s!\n", quantidade, valorPago, this.cliente);

            if (this.parcelasPagas == this.totalParcelas) {
                this.quitado = true;
                System.out.println("O empréstimo do " + this.cliente + " foi quitado.");
            }
        } else if (this.quitado) {
            System.out.println(this.cliente + " já quitou tudo!");
        } else if (quantidade <= 0) {
            System.out.println("Quantidade inválida");
        } else {
            System.out.println("Quantidade não pode ser maior que parcelas restantes");
            System.out.println("Faltam: " + parcelasRestantes);
        }
    }

    void exibirResumo() {
        int parcelasRestantes = this.totalParcelas - this.parcelasPagas;
        double saldoDevedor = parcelasRestantes * this.valorParcela;
        System.out.println("Cliente: " + this.cliente);
        System.out.println("Valor total: " + this.valorTotal);
        System.out.println("Valor de cada parcela: " + this.valorParcela);
        System.out.println("Parcelas pagas: " + this.parcelasPagas + " de " + this.totalParcelas);
        System.out.println("Saldo devedor: " + saldoDevedor);
        System.out.println("Parcelas restantes: " + parcelasRestantes);
        System.out.println("Está quitado: " + this.quitado);
    }
}
