package programacaoPOO.fundamentos;

public class Pessoa {
    String primeiro;
    String ultimo;


    Pessoa(String primeiro, String ultimo){
        this.primeiro = primeiro;
        this.ultimo = ultimo;
    }

    void mostrarNome(){
        System.out.println("Seu nome é: " + this.primeiro + " " + this.ultimo);
    }
}
