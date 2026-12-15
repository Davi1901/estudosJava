package programacaoPOO.fundamentos.exerciciosPOO;

public class CartaoApp {
    public static void main(String[] args){
        CartaoCredito cartaoCredito1 = new CartaoCredito();
        CartaoCredito cartaoCredito2 = new CartaoCredito();

        cartaoCredito1.nome = "Davi Bitencourt da Rocha";
        cartaoCredito2.nome = "Lionel Messi";

        cartaoCredito1.comprar(1200.00);
        cartaoCredito1.comprar(1000.0);
        cartaoCredito1.pagarFatura(500);
        cartaoCredito1.comprar(800.00);
        cartaoCredito1.exibirResumo();
        System.out.println("------------------------");

        cartaoCredito2.bloquearCartao();
        cartaoCredito2.comprar(300.0);
        cartaoCredito2.exibirResumo();
    }
}
