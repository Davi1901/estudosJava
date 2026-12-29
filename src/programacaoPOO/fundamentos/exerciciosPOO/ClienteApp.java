package programacaoPOO.fundamentos.exerciciosPOO;

public class ClienteApp {
    public static void main(String[] args){
        ClienteVip clienteVip = new ClienteVip("Davi", "123.456.789-00", 5000.0);
        ClienteVip clienteVip2 = new ClienteVip("Dexter", "433.936.458.46");



        clienteVip.exibirDados();
        clienteVip.exibirLimite();
        System.out.println("----------------------------");

        clienteVip2.exibirDados();
        clienteVip2.exibirLimite();
    }
}
