package programacaoPOO.fundamentos.exerciciosPOO;

public class CartaoDeCredito {
    String titular;
    double limite;
    int diaVencimento;
    boolean ativo;

    CartaoDeCredito(){
        this.titular = "Não informado";
        this.limite = 500.0;
        this.diaVencimento = 10;
        this.ativo = false;
    }

    CartaoDeCredito(String titular){
        this.titular = titular;
        this.limite = 1000.0;
        this.diaVencimento = 10;
        this.ativo = true;
    }

    CartaoDeCredito(String titular, double limite){
        this.titular = titular;
        this.limite = limite;
        this.diaVencimento = 10;
        this.ativo = true;
    }

    CartaoDeCredito(String titular, int diaVencimento){
        this.titular = titular;
        this.limite = 1000.0;
        this.diaVencimento = diaVencimento;
        this.ativo = true;
    }

    CartaoDeCredito(String titular, double limite, int diaVencimento){
        this.titular = titular;
        this.limite = limite;
        this.diaVencimento = diaVencimento;
        this.ativo = true;
    }

    void exibirDados(){
        System.out.println("Titular: " + this.titular);
        System.out.printf("Limite: R$%.2f\n", this.limite);
        System.out.println("Dia do vencimento: " + this.diaVencimento);
        System.out.println("Está ativo: " + this.ativo);
    }
}
