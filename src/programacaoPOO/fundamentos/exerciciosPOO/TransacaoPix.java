package programacaoPOO.fundamentos.exerciciosPOO;

public class TransacaoPix {
    String remetente;
    String destinatario;
    double valor;
    String descricao;
    static int totalTransacoes = 0;
    static double volumeTotal = 0.0;
    static int transacoesAltas = 0;

    TransacaoPix(String destinatario, double valor) {
        this.remetente = "Cliente padrão";
        this.destinatario = destinatario;
        this.valor = valor;
        this.descricao = "Transferência Pix";
        totalTransacoes++;
        volumeTotal += this.valor;
        if (this.valor > 1000.0) {
            transacoesAltas++;
        }
    }

    TransacaoPix(double valor, String descricao) {
        this.remetente = "Cliente padrão";
        this.destinatario = "Chave aleatória";
        this.valor = valor;
        this.descricao = descricao;
        totalTransacoes++;
        volumeTotal += this.valor;
        if (this.valor > 1000.0) {
            transacoesAltas++;
        }
    }

    TransacaoPix(String remetente, String destinatario, double valor) {
        this.remetente = remetente;
        this.destinatario = destinatario;
        this.valor = valor;
        this.descricao = "Transferência Pix";
        totalTransacoes++;
        volumeTotal += this.valor;
        if (this.valor > 1000.0) {
            transacoesAltas++;
        }
    }

    TransacaoPix(String remetente, String destinatario, double valor, String descricao) {
        this.remetente = remetente;
        this.destinatario = destinatario;
        this.valor = valor;
        this.descricao = descricao;
        totalTransacoes++;
        volumeTotal += this.valor;
        if (this.valor > 1000.0) {
            transacoesAltas++;
        }
    }

    void exibirComprovante() {
        System.out.println("Remetente: " + this.remetente);
        System.out.println("Destinatário: " + this.destinatario);
        System.out.printf("Valor: R$%.2f\n", this.valor);
        System.out.println("Descrição: " + this.descricao);
    }

    static void exibirResumoGeral() {
        System.out.println("--- RESUMO GERAL DO PIX ---");
        System.out.println("Total de transações: " + totalTransacoes);
        System.out.printf("Volume total movimentado: R$%.2f\n", volumeTotal);
        System.out.printf("Transações acima de R$1000,00: %d\n", transacoesAltas);
        System.out.println("=================================");
    }
}
