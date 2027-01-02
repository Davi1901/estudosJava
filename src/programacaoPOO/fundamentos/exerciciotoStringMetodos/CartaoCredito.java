package programacaoPOO.fundamentos.exerciciotoStringMetodos;

public class CartaoCredito extends Cartao {
    double limiteDisponivel;

    CartaoCredito(String titular, String finalCartao) {
        super(titular, finalCartao);
        this.limiteDisponivel = 1000.0;
    }

    CartaoCredito(String titular, String finalCartao, double limiteDisponivel) {
        super(titular, finalCartao);
        if (limiteDisponivel < 0) {
            this.limiteDisponivel = 0.0;
        } else {
            this.limiteDisponivel = limiteDisponivel;
        }
    }

    void comprar(double valor) {
        if (this.ativo && valor > 0 && valor <= this.limiteDisponivel) {
            this.limiteDisponivel -= valor;
            System.out.printf("Compra no crédito aprovada: R$%.2f\n", valor);
        } else {
            System.out.println("Compra no crédito negada");
        }
    }

    @Override
    public String toString() {
        return "Crédito -> " + super.toString() + " | Limite disponível: " + String.format("R$%.2f", this.limiteDisponivel);
    }
}
