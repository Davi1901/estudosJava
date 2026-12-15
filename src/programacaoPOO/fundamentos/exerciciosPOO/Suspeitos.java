package programacaoPOO.fundamentos.exerciciosPOO;

public class Suspeitos {
    String nomeSuspeitos = "Arthur Michael";
    String crime = "Mata em ciclos de 4";
    int qtdVitimas = 216;
    boolean ehSerieKiller = true;


    void codigoHarry(){
        if (ehSerieKiller){
            System.out.println("Se encaixa no código!");
        } else {
            System.out.println("É inocente, então não se encaixa no código!");
        }
    }

    void exibirFicha(){
        System.out.println("Nome: " + nomeSuspeitos);
        System.out.println("Crime: " + crime);
        System.out.println("Quantidade de vitimas: " + qtdVitimas);
        System.out.println("Ele é um serial Killer: " + ehSerieKiller);
    }

    void inocente(){
        nomeSuspeitos = "Rita Morgan";
        ehSerieKiller = false;
        crime = "Nenhum";
        qtdVitimas = 0;
    }
}
