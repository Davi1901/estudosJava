package programacaoPOO.fundamentos;

import javax.swing.*;

public class Abstraction {
    public static void main(String[] args) {
        Circulo circulo = new Circulo(3);
        Triangulo triangulo = new Triangulo(4, 5);
        Retangulo retangulo = new Retangulo(6, 7);

        System.out.println(circulo.area());
        System.out.println(triangulo.area());
        System.out.println(retangulo.area());

    }
}
