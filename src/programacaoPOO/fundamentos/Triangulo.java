package programacaoPOO.fundamentos;

public class Triangulo extends Forma {

    double base;
    double altura;

    Triangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    @Override
    double area() {
        return 0.5 * this.base * this.altura;
    }

}
