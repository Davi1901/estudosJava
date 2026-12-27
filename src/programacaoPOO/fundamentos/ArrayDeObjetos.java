package programacaoPOO.fundamentos;

public class ArrayDeObjetos {
    public static void main(String[] args){

        CarroArray[] carros = {new CarroArray("Mustang", "Preto"), new CarroArray("Impala 67", "Preto"), new CarroArray("Camaro", "Amarelo")};

        for (CarroArray carro : carros){
            carro.cor = "Preto";
        }

        for (CarroArray carro : carros){
            carro.dirigir();
        }
    }
}
