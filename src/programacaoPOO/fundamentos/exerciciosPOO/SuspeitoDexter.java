package programacaoPOO.fundamentos.exerciciosPOO;

public class SuspeitoDexter {
    String nome;
    String crime;
    int qtdVitimas;
    boolean capturado;

    SuspeitoDexter(String nome, String crime, int qtdVitimas){
        this.nome = nome;
        this.crime = crime;
        this.qtdVitimas = qtdVitimas;
        this.capturado = false;
    }

    void capturar(){
        if (!capturado){
            System.out.println(this.nome + " foi capturado!");
            this.capturado = true;
        } else {
            System.out.println(this.nome + " já foi capturado!");
        }
    }

    void exibirFicha(){
        System.out.println("Nome: " + this.nome);
        System.out.println("Crime: " + this.crime);
        System.out.println("Vitimas: " + this.qtdVitimas);
        System.out.println("Capturado: " + this.capturado);
    }
}
