package programacaoPOO.fundamentos.exerciciosPOO;

public class CartaoCredito {
    String nome = "Cliente sem nome";
    double limite = 2000.0;
    double fatura = 0;
    boolean status = true;


    void comprar(double valor){
        double limiteDisponivel = limite - fatura;
        if (status && valor > 0 && valor <= limiteDisponivel){
            fatura += valor;
            System.out.printf("Compra de R$%.2f aprovada!\n", valor);
        } else if (!status){
            System.out.println("Compra negada! cartão inativo.");
        } else if (valor <= 0){
            System.out.println("Compra negada! compra não pode ser menor ou igual a zero");
        } else {
            System.out.println("Compra negada! Limite indisponível.");
        }
    }

    void pagarFatura(double valorPagamento){
        if (valorPagamento > 0 &&  valorPagamento <= fatura){
            fatura -= valorPagamento;
            System.out.printf("Valor pago R$%.2f\n", valorPagamento);
        } else {
            System.out.println("Operação negada! Tente novamente.");
        }
    }

    void bloquearCartao(){
        status = false;
        System.out.println("Cartão bloqueado!");
    }

    void exibirResumo(){
        System.out.println("Titular: " + nome);
        System.out.println("Limite total do cartão: " + limite);
        System.out.println("Valor da fatura atual: " + fatura);
        System.out.println("Limite disponível: " + (limite - fatura));
        System.out.println("Cartão está ativo: " + status);
    }
}
