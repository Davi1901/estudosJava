package programacaoPOO.fundamentos;

public class Construtores {
    public static void main(String[] args){
        Estudantes estudantes1 = new Estudantes("Davi", 21, 5.6);
        Estudantes estudantes2 = new Estudantes("Raphinha", 30, 11);
        Estudantes estudantes3 = new Estudantes("Dexter", 49, 1.9);

        estudantes1.estudo();
        estudantes2.estudo();
        estudantes3.estudo();
    }
}
