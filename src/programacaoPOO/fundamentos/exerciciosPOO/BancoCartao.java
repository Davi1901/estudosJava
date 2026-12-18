package programacaoPOO.fundamentos.exerciciosPOO;

public class BancoCartao {
    public static void main(String[] args){
        CartaoCliente cartaoCliente1 = new CartaoCliente("Davi", 2500.0);
        CartaoCliente cartaoCliente2 = new CartaoCliente("Raphinha", 10000.0);

        cartaoCliente1.comprar(1800.0);
        cartaoCliente1.comprar(1000.0);
        cartaoCliente1.pagarFatura(600.0);
        cartaoCliente1.comprar(1000.0);
        cartaoCliente1.exibirResumo();
        System.out.println("----------------");

        cartaoCliente2.comprar(4000.0);
        cartaoCliente2.bloquear();
        cartaoCliente2.comprar(500.0);
        cartaoCliente2.pagarFatura(1500.0);
        cartaoCliente2.exibirResumo();





    }
}
