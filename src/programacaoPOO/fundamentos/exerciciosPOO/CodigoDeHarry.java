package programacaoPOO.fundamentos.exerciciosPOO;

public class CodigoDeHarry {
    public static void main(String[] args){

        Suspeitos suspeitos1 = new Suspeitos();
        Suspeitos suspeitos2 = new Suspeitos();

        suspeitos1.exibirFicha();
        suspeitos1.codigoHarry();
        System.out.println("-------------");

        suspeitos2.inocente();
        suspeitos2.exibirFicha();
        suspeitos2.codigoHarry();


    }
}
