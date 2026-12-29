package programacaoPOO.fundamentos.exerciciosPOO;

public class ClienteVip extends ClienteBanco{
    double limiteCredito;

    ClienteVip(String nome, String cpf, double limiteCredito){
        super(nome, cpf);
        this.limiteCredito = limiteCredito;
        System.out.println("2. Construtor de ClienteVip rodou.");
    }

    void exibirLimite(){
        System.out.printf("Limite Crédito: R$%.2f\n", this.limiteCredito);
    }
}
