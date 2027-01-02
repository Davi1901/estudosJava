package programacaoPOO.fundamentos.exerciciotoStringMetodos;

public class CentralCartoes {
    public static void main(String[] args) {
        Cartao.exibirTotalCartoes();

        CartaoBasico cartaoBasico1 = new CartaoBasico("Davi", "1234");
        CartaoCredito cartaoCredito1 = new CartaoCredito("Lamine Yamal", "1010");
        CartaoCredito cartaoCredito2 = new CartaoCredito("Dexter Morgan", "9901", 2500.0);
        CartaoDebito cartaoDebito1 = new CartaoDebito("Pedri", "0808", 800.0);
        CartaoDebito cartaoDebito2 = new CartaoDebito("Angel Batista", "4422", -300.0);

        System.out.println(cartaoBasico1);
        cartaoBasico1.bloquear();
        System.out.println("Atualizado: " + cartaoBasico1);
        System.out.println("-------------------------------");

        cartaoCredito1.comprar(350.0);
        cartaoCredito1.comprar(700.0);
        System.out.println(cartaoCredito1);
        System.out.println("-------------------------------");

        cartaoCredito2.bloquear();
        cartaoCredito2.comprar(100.0);
        System.out.println("Bloqueado: " + cartaoCredito2);
        System.out.println("-------------------------------");

        cartaoDebito1.comprar(-50.0);
        cartaoDebito1.comprar(240.50);
        System.out.println(cartaoDebito1);
        System.out.println("-------------------------------");

        System.out.println(cartaoDebito2);
        System.out.println("-------------------------------");

        Cartao.exibirTotalCartoes();


    }
}
