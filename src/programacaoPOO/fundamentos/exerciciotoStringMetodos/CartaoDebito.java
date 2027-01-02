package programacaoPOO.fundamentos.exerciciotoStringMetodos;

public class CartaoDebito extends Cartao {
    double saldo;

    CartaoDebito(String titular, String finalCartao) {
        super(titular, finalCartao);
        this.saldo = 0.0;
    }

    CartaoDebito(String titular, String finalCartao, double saldo) {
        super(titular, finalCartao);
        if (saldo < 0){
            this.saldo = 0.0;
        } else {
            this.saldo = saldo;
        }
    }

    void comprar(double valor) {
        if (this.ativo && valor > 0 && valor <= this.saldo) {
            this.saldo -= valor;
            System.out.printf("Compra no débito aprovada: R$%.2f\n", valor);
        } else {
            System.out.println("Compra no débito negada");
        }
    }

    @Override
    public String toString() {
        return "Débito -> " + super.toString() + " | Saldo: " + String.format("R$%.2f", this.saldo);
    }
}
