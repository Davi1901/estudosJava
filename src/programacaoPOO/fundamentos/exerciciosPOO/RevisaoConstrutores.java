package programacaoPOO.fundamentos.exerciciosPOO;

public class RevisaoConstrutores {
    String nomeSerie;
    int qtdTemporadas;
    String nomeProtagonista;


    RevisaoConstrutores(){
        this.nomeSerie = "Não fornecido";
        this.qtdTemporadas = 0;
        this.nomeProtagonista = "Não fornecido";
    }

    RevisaoConstrutores(String nomeSerie){
        this.nomeSerie = nomeSerie;
        this.qtdTemporadas = 0;
        this.nomeProtagonista = "Não fornecido";
    }

    RevisaoConstrutores(String nomeSerie, int qtdTemporadas, String nomeProtagonista){
        this.nomeSerie = nomeSerie;
        this.qtdTemporadas = qtdTemporadas;
        this.nomeProtagonista = nomeProtagonista;
    }

    RevisaoConstrutores(String nomeSerie, String nomeProtagonista, int qtdTemporadas){
        this.nomeSerie = nomeSerie;
        this.nomeProtagonista = nomeProtagonista;
        this.qtdTemporadas = qtdTemporadas;
    }

    void exibir(){
        System.out.println("Nome Série: " + this.nomeSerie);
        System.out.println("Quantidade de temporadas: " + this.qtdTemporadas);
        System.out.println("Nome do protagonista: " + this.nomeProtagonista);
    }
}
