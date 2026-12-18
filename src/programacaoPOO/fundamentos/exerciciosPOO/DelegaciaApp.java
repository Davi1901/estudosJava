package programacaoPOO.fundamentos.exerciciosPOO;

public class DelegaciaApp {
    public static void main(String[] args){
        SuspeitoDexter suspeitoDexter1 = new SuspeitoDexter("Brian Moser", "Assassino do caminhão de gelo", 15);
        SuspeitoDexter suspeitoDexter2 = new SuspeitoDexter("Travis Marshall", "Serial Killer religioso", 51);

        suspeitoDexter1.capturar();
        suspeitoDexter1.capturar();
        suspeitoDexter1.exibirFicha();
        System.out.println("--------------");

        suspeitoDexter2.exibirFicha();
    }
}
