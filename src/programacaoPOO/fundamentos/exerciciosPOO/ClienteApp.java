package programacaoPOO.fundamentos.exerciciosPOO;

public class ClienteApp {
    public static void main(String[] args){
        ClienteVip clienteVip = new ClienteVip("Davi", "123.456.789-00", 5000.0);


        clienteVip.exibirDados();
        clienteVip.exibirLimite();
    }
}
