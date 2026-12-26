package programacaoPOO.fundamentos;

public class Usuario {
    String nomeUsuario;
    String email;
    int idade;


    Usuario() {
        this.nomeUsuario = "Sem nome";
        this.email = "Não fornecido";
        this.idade = 0;
    }

    Usuario(String nomeUsuario) {
        this.nomeUsuario = nomeUsuario;
        this.email = "Não fornecido";
        this.idade = 0;
    }

    Usuario(String nomeUsuario, String email) {
        this.nomeUsuario = nomeUsuario;
        this.email = email;
        this.idade = 0;
    }

    Usuario(String nomeUsuario, String email, int idade) {
        this.nomeUsuario = nomeUsuario;
        this.email = email;
        this.idade = idade;
    }
}
