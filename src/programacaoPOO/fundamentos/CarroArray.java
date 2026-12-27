package programacaoPOO.fundamentos;

public class CarroArray {
    String modelo;
    String cor;

    CarroArray(String modelo, String cor){
        this.modelo = modelo;
        this.cor = cor;
    }

    void dirigir(){
        System.out.println("Você está dirigindo o " + this.modelo + " " + this.cor);
    }
}
