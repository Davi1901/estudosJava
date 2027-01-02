package programacaoPOO.fundamentos;

public class Car {
    String marca;
    String modelo;
    int ano;
    String cor;

    Car(String marca, String modelo, int ano, String cor){
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.cor = cor;
    }

    @Override
    public String toString(){
        return "Carro: " + this.marca + " " + this.modelo + " " + this.cor + " " + this.ano;

    }
}
