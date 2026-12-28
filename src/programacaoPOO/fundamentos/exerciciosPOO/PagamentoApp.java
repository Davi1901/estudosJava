package programacaoPOO.fundamentos.exerciciosPOO;

public class PagamentoApp {
    public static void main(String[] args) {
        Pagamento.exibirResumoBanco();
        PagamentoBoleto boleto1 = new PagamentoBoleto("Davi", 500.0);
        PagamentoBoleto boleto2 = new PagamentoBoleto("Raphinha", 1000.0, 4);
        PagamentoCartao cartao1 = new PagamentoCartao("Lamine Yamal", 400.0);
        PagamentoCartao cartao2 = new PagamentoCartao("Dexter", 1200.0, 4);

        boleto1.aplicarMulta();
        boleto1.confirmar();
        boleto1.exibirComprovante();
        System.out.println("---------------------");

        boleto2.aplicarMulta();
        boleto2.confirmar();
        boleto2.confirmar();
        boleto2.exibirComprovante();
        System.out.println("---------------------");

        cartao1.exibirComprovante();
        cartao1.exibirParcelamento();
        System.out.println("---------------------");

        cartao2.confirmar();
        cartao2.exibirComprovante();
        cartao2.exibirParcelamento();
        System.out.println("---------------------");

        Pagamento.exibirResumoBanco();


    }
}
