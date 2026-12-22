package programacaoPOO.fundamentos.exerciciosPOO;

public class Investimento {
    String titular;
    String objetivo;
    double meta;
    double taxaRendimento;
    double saldo;
    double totalAportado;
    boolean metaAtingida;
    boolean encerrado;

    Investimento(String titular, String objetivo, double meta, double aporteInicial, double taxaPercentual) {
        this.titular = titular;
        this.objetivo = objetivo;
        this.meta = meta;
        this.taxaRendimento = taxaPercentual / 100.0;
        this.saldo = aporteInicial;
        this.totalAportado = aporteInicial;
        this.metaAtingida = false;
        this.encerrado = false;
        if (this.saldo >= this.meta) {
            this.metaAtingida = true;
        }
    }

    void aplicar(double valor) {
        if (!this.encerrado && valor > 0) {
            this.saldo += valor;
            this.totalAportado += valor;
            System.out.printf("Aplicação de R$%.2f confirmada para %s! (Total aportado: R$%.2f)\n", valor, this.titular, this.totalAportado);

            if (!this.metaAtingida && this.saldo >= this.meta) {
                this.metaAtingida = true;
                System.out.println("Parabéns, " + this.titular + "! Meta do objetivo " + this.objetivo + " atingida!");
            }
        } else if (this.encerrado) {
            System.out.println("Operação encerrada");
        } else {
            System.out.println("Aplicação negada para " + this.titular + ": valor inválido.");
        }
    }

    void resgatar(double valor) {
        if (!this.encerrado && valor > 0 && valor <= this.saldo) {
            this.saldo -= valor;
            System.out.printf("Valor resgatado por %s: (R$%.2f)\n", this.titular, valor);
        } else if (this.encerrado) {
            System.out.println("Já foi encerrado!");
        } else if (valor <= 0) {
            System.out.printf("Resgate negado para %s: valor inválido\n", this.titular);
        } else {
            System.out.println("Resgate negado para " + this.titular + ": saldo insuficiente.");
        }
    }

    void encerrarComRendimento() {
        if (!this.encerrado) {
            double rendimento = this.saldo * this.taxaRendimento;
            double valorResgate = this.saldo + rendimento;
            this.saldo = 0.0;
            this.encerrado = true;
            System.out.printf("Investimento %s de %s encerrado! Resgate total: R$%.2f (rendimento de R$%.2f).\n", this.objetivo, this.titular, valorResgate, rendimento);
        } else {
            System.out.println("Operação cancelada: investimento já foi encerrado.");
        }
    }

    void exibirResumo() {
        double faltaParaMeta = this.meta - this.saldo;
        if (this.encerrado || faltaParaMeta < 0) {
            faltaParaMeta = 0.0;

        }

        System.out.println("Titular: " + this.titular);
        System.out.println("Objetivo: " + this.objetivo);
        System.out.println("Meta: " + this.meta);
        System.out.println("Taxa de rendimento: " + (this.taxaRendimento * 100) + "%");
        System.out.println("Total aportado: " + this.totalAportado);
        System.out.println("Saldo atual: " + this.saldo);
        System.out.println("Falta para a meta: " + faltaParaMeta);
        System.out.println("Meta foi atingida: " + this.metaAtingida);
        System.out.println("O investimento foi encerrado: " + this.encerrado);
    }
}
