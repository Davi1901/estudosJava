package programacaoPOO.fundamentos;

public class ContrutoresOverloaded {
    public static void main(String[] args) {
        Usuario usuario1 = new Usuario("Davi");
        Usuario usuario2 = new Usuario("Raphinha", "raphinhagoat1901@gmail.com");
        Usuario usuario3 = new Usuario("Dexter", "dexterseriallkiller1901@gmail.com", 51);
        Usuario usuario4 = new Usuario();

        System.out.println("Nome: " + usuario1.nomeUsuario);
        System.out.println("Email: " + usuario1.email);
        System.out.println("Idade: " + usuario1.idade);
        System.out.println("------------------");

        System.out.println("Nome: " + usuario2.nomeUsuario);
        System.out.println("Email: " + usuario2.email);
        System.out.println("Idade: " + usuario2.idade);
        System.out.println("------------------");

        System.out.println("Nome: " + usuario3.nomeUsuario);
        System.out.println("Email: " + usuario3.email);
        System.out.println("Idade: " + usuario3.idade);
        System.out.println("-------------------");

        System.out.println("Nome:" + usuario4.nomeUsuario);
        System.out.println("Email:" + usuario4.email);
        System.out.println("Idade:" + usuario4.idade);
    }
}
