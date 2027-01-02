package programacaoPOO.fundamentos;

public class Circulo extends Forma {

    double raio;

    Circulo(double raio) {
        this.raio = raio;
    }

    @Override
    double area() {
        return Math.PI * this.raio * this.raio;
    }

}
