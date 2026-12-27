package programacaoPOO.fundamentos;

public class Amigo {
    static int numDeAmigos;
    String nome;

    Amigo(String nome){
        this.nome = nome;
        numDeAmigos++;
    }

    static void mostrarAmigos(){
        System.out.println("Você tem " + numDeAmigos + " amigos");
    }
}
