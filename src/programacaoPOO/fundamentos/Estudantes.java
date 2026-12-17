package programacaoPOO.fundamentos;

public class Estudantes {
    String nome;
    int idade;
    double gpa;
    boolean estaMatriculado;

    Estudantes(String nome, int idade, double gpa){
        this.nome = nome;
        this.idade = idade;
        this.gpa = gpa;
        this.estaMatriculado = true;

    }

    void estudo(){
        System.out.println(this.nome + " esta estudando.");
    }
}
