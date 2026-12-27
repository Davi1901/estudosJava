package programacaoPOO.fundamentos.exerciciosPOO;

public class TransacaoPixApp {
    public static void main(String[] args) {
        TransacaoPix.exibirResumoGeral();


        TransacaoPix[] transacaoPix = {new TransacaoPix("Raphinha", 350.0),
                new TransacaoPix(1500.0, "Pagamento aluguel"),
                new TransacaoPix("Davi", "Lamine Yamal", 800.0),
                new TransacaoPix("Dexter", "Messi", 2200.0, "Compra ingresso"),
                new TransacaoPix("Pedri", 150.0)};

        for (TransacaoPix pix : transacaoPix) {
            pix.exibirComprovante();
            System.out.println("--------------------");
        }
        TransacaoPix.exibirResumoGeral();

    }
}
