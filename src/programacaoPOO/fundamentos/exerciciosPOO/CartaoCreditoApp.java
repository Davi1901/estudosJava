package programacaoPOO.fundamentos.exerciciosPOO;


public class CartaoCreditoApp {
    public static void main(String[] args){
        CartaoDeCredito cartaoDeCredito1 = new CartaoDeCredito();
        CartaoDeCredito cartaoDeCredito2 = new CartaoDeCredito("Davi");
        CartaoDeCredito cartaoDeCredito3 = new CartaoDeCredito("Dexter", 4500.0);
        CartaoDeCredito cartaoDeCredito4 = new CartaoDeCredito("Raphinha", 20);
        CartaoDeCredito cartaoDeCredito5 = new CartaoDeCredito("Messi", 12000.0, 5);

        cartaoDeCredito1.exibirDados();
        System.out.println("-------------------");

        cartaoDeCredito2.exibirDados();
        System.out.println("-------------------");

        cartaoDeCredito3.exibirDados();
        System.out.println("-------------------");

        cartaoDeCredito4.exibirDados();
        System.out.println("-------------------");

        cartaoDeCredito5.exibirDados();



    }
}
