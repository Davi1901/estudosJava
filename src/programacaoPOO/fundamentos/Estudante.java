package programacaoPOO.fundamentos;

public class Estudante extends Pessoa{
    double gpa;

    Estudante(String primeiro, String ultimo, double gpa){
        super(primeiro, ultimo);
        this.gpa = gpa;
    }

    void mostrarGpa(){
        System.out.println(this.primeiro + " tem o gpa de: " + this.gpa);
    }

}
