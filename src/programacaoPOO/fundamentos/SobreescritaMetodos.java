package programacaoPOO.fundamentos;

public class SobreescritaMetodos {
    public static void main(String[] args){
        GatoFilho gatoFilho = new GatoFilho();
        Aguia aguia = new Aguia();
        Peixe peixe = new Peixe();

        gatoFilho.move();
        aguia.move();
        peixe.move();
    }
}
