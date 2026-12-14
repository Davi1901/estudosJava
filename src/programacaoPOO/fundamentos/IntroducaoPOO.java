package programacaoPOO.fundamentos;

import java.util.Random;
import java.util.Scanner;

public class IntroducaoPOO {
    public static void main(String[] args){

        Carro carro1 = new Carro();
        Carro carro2 = new Carro();

        System.out.println(carro1.marca + " " +  carro1.modelo);
        System.out.println(carro2.marca + " " + carro2.modelo);
    }
}
