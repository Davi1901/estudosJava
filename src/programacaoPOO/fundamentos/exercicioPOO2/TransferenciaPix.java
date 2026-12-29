package programacaoPOO.fundamentos.exercicioPOO2;

public class TransferenciaPix extends Transferencia {
    String chavePix;
    boolean noturno;

    TransferenciaPix(String remetente, double valor, String chavePix) {
        super(remetente, valor);
        this.chavePix = chavePix;
        this.noturno = false;
    }

    TransferenciaPix(String remetente, double valor, String chavePix, boolean noturno) {
        super(remetente, valor);
        this.chavePix = chavePix;
        this.noturno = noturno;
    }

    void validarLimite() {
        if (this.noturno && this.valor > 1000.0) {
            this.valor = 1000.0;
            System.out.printf("Aviso: valor ajustado para o limite noturno de R$%.2f\n", this.valor);
        }
    }

    void exibirChave() {
        System.out.println("Chave Pix: " + this.chavePix);
        System.out.println("Noturno: " + this.noturno);
    }
}
