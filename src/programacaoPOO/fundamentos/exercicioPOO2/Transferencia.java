package programacaoPOO.fundamentos.exercicioPOO2;

public class Transferencia {
    String remetente;
    double valor;
    boolean concluida;
    static int totalTransferencias = 0;
    static double volumeConcluido = 0.0;

    Transferencia(String remetente, double valor) {
        this.remetente = remetente;
        if (valor < 0) {
            this.valor = 0.0;
        } else {
            this.valor = valor;
        }
        totalTransferencias++;
        this.concluida = false;
    }

    void executar() {
        if (!this.concluida && this.valor > 0) {
            this.concluida = true;
            volumeConcluido += this.valor;
        }
    }

    void exibirComprovante() {
        System.out.println("Remetente: " + this.remetente);
        System.out.printf("Valor: R$%.2f\n", this.valor);
        System.out.println("Está concluída: " + this.concluida);
    }

    static void exibirResumo() {
        System.out.println("--- RESUMO DE TRANSFERÊNCIAS ---");
        System.out.println("Total de transferências criadas: " + totalTransferencias);
        System.out.printf("Volume concluído: R$%.2f\n", volumeConcluido);
        System.out.println("=====================================");
    }
}
