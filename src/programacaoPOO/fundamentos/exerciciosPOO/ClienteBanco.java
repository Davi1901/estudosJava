package programacaoPOO.fundamentos.exerciciosPOO;

public class ClienteBanco {
    String nome;
    String cpf;

    ClienteBanco(String nome, String cpf){
        this.nome = nome;
        this.cpf = cpf;
        System.out.println("1. Construtor de ClienteBanco rodou");
    }


    void exibirDados(){
        System.out.println("Nome: " + this.nome);
        System.out.println("CPF: " + this.cpf);
    }
}
