package programacaoPOO.fundamentos.exerciciosPOO;

public class Pagamento {
    String pagador;
    double valor;
    boolean pago;
    static int totalPagamentos = 0;
    static double volumeTotal = 0.0;

    Pagamento(String pagador, double valor){
        this.pagador = pagador;
        this.valor = valor;
        this.pago = false;
        totalPagamentos++;
    }

    void confirmar() {
        if (!this.pago) {
            this.pago = true;
            volumeTotal += valor;
        }
    }

    void exibirComprovante() {
        System.out.println("Pagador: " + this.pagador);
        System.out.printf("Valor: R$%.2f\n", this.valor);
        System.out.println("Está pago: " + this.pago);
    }

    static void exibirResumoBanco() {
        System.out.println("--- RESUMO DO BANCO ---");
        System.out.println("Total de pagamentos criados: " + totalPagamentos);
        System.out.printf("Volume total pago: R$%.2f\n", volumeTotal);
        System.out.println("=================================");
    }

}
