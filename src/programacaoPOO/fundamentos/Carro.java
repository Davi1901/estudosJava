package programacaoPOO.fundamentos;

public class Carro {
    String marca = "Ford";
    String modelo = "Mustang";
    int ano = 2026;
    double preco = 58000.99;
    boolean estaRodando = false;

    void comecar(){
        estaRodando = true;
        System.out.println("Você ligou o motor");
    }

    void desligar(){
        estaRodando = false;
        System.out.println("Você desligou o motor");
    }

    void dirigir(){
        System.out.println("Você está dirigindo um " + modelo);
    }

    void frear(){
        System.out.println("Você freia o " + modelo);
    }

}
