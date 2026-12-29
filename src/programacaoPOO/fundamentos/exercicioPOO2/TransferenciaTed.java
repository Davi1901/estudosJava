package programacaoPOO.fundamentos.exercicioPOO2;

public class TransferenciaTed extends Transferencia {
    double taxa;

    TransferenciaTed(String remetente, double valor) {
        super(remetente, valor);
        this.taxa = 12.0;
    }

    TransferenciaTed(String remetente, double valor, double taxa) {
        super(remetente, valor);
        this.taxa = taxa;
    }

    void aplicarTaxa() {
        if (this.valor > 0 && !this.concluida) {
            this.valor += this.taxa;
        }

    }

    void exibirTaxa() {
        System.out.printf("Taxa: R$%.2f\n", this.taxa);
    }
}
