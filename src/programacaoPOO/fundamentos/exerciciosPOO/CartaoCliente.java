package programacaoPOO.fundamentos.exerciciosPOO;

public class CartaoCliente {
    String titular;
    double limiteTotal;
    double faturaAtual;
    boolean ativo;


    CartaoCliente(String titular, double limiteTotal){
        this.titular = titular;
        this.limiteTotal = limiteTotal;
        this.faturaAtual = 0.0;
        this.ativo = true;

    }

    void comprar(double valor){
        double limiteDisponivel = limiteTotal - faturaAtual;
        if (ativo && valor > 0 && valor <= limiteDisponivel){
            faturaAtual += valor;
            System.out.printf("Compra de R$%.2f aprovada no cartão de %s\n", valor, titular);
        } else if (!ativo){
            System.out.println("Compra negada para " + titular + ": cartão bloqueado.");
        } else if (valor <= 0){
            System.out.println("ERRO, compra não pode ser menor ou igual a zero!");
        } else {
            System.out.printf("Compra negada para %s: limite insuficiente.\n", titular);
        }
    }

    void pagarFatura(double valor){
        if (valor > 0 && valor <= faturaAtual){
            faturaAtual -= valor;
            System.out.printf("Pagamento de R$%.2f confirmado para %s\n", valor, titular );
        } else if (valor <= 0){
            System.out.println("Valor do pagamento não pode ser menor ou igual a zero!");
        } else {
            System.out.println("Valor do pagamento deve ser menor ou igual ao valor da fatura");
        }
    }

    void bloquear(){
        ativo = false;
        System.out.println("Cartão de " + titular + " bloqueado!");
    }

    void exibirResumo(){
        System.out.println("Titular: " + titular);
        System.out.println("Limite total: " + limiteTotal);
        System.out.println("Fatura atual: " + faturaAtual);
        System.out.println("Limite disponível: " + (limiteTotal - faturaAtual));
        System.out.println("Cartão está ativo: " + ativo);
    }
}
