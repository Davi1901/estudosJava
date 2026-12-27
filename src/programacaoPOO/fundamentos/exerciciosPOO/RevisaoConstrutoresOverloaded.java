package programacaoPOO.fundamentos.exerciciosPOO;

public class RevisaoConstrutoresOverloaded {
    public static void main(String[] args){
        RevisaoConstrutores revisaoConstrutores1 = new RevisaoConstrutores();
        RevisaoConstrutores revisaoConstrutores2 = new RevisaoConstrutores("Dexter");
        RevisaoConstrutores revisaoConstrutores3 = new RevisaoConstrutores("Breaking bad", 5, "Walter White");
        RevisaoConstrutores revisaoConstrutores4 = new RevisaoConstrutores("The Boys", "Bruto", 5);

        revisaoConstrutores1.exibir();
        System.out.println("-------------------------------------");

        revisaoConstrutores2.exibir();
        System.out.println("-------------------------------------");

        revisaoConstrutores3.exibir();
        System.out.println("-------------------------------------");

        revisaoConstrutores4.exibir();





    }
}
