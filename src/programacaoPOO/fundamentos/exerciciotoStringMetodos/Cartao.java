package programacaoPOO.fundamentos.exerciciotoStringMetodos;

public class Cartao {
    String titular;
    String finalCartao;
    boolean ativo;
    static int totalCartoes = 0;

    Cartao(String titular, String finalCartao) {
        this.titular = titular;
        this.finalCartao = finalCartao;
        this.ativo = true;
        totalCartoes++;
    }

    void bloquear() {
        this.ativo = false;
    }

    static void exibirTotalCartoes() {
        System.out.println("Total de cartões emitidos: " + totalCartoes);
    }

    @Override
    public String toString() {
        return "Titular: " + this.titular + " | Final: " + this.finalCartao + " | Ativo: " + this.ativo;
    }

}
