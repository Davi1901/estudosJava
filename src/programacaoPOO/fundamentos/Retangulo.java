package programacaoPOO.fundamentos;

public class Retangulo extends Forma {

    double comprimento;
    double largura;

    Retangulo(double comprimento, double largura) {
        this.comprimento = comprimento;
        this.largura = largura;
    }

    @Override
    double area() {
        return this.comprimento * this.largura;
    }
}
