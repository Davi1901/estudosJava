package exercicio5;

public class MonitoramentoPix {
    public static void main(String[] args){
        double[][] pixDoDia = {{150,250,100}, {1500.99,999.99}, {300,50,30,1000}};
        double limite = 1200;
        System.out.printf("Quantidade de transações suspeita: %d\n", contarTransacoesSuspeitas(pixDoDia, limite));
        System.out.printf("O maior pix do dia foi: R$%.2f\n", calcularMaiorPixCliente("Davi", pixDoDia[2]));
        System.out.printf("O maior pix do dia foi: R$%.2f\n", calcularMaiorPixCliente("Raphinha"));

    }
    static int contarTransacoesSuspeitas(double[][] lotesPix, double valorLimite){
        if (lotesPix.length == 0){
            return 0;
        }
        int qtdPixMaiores = 0;
        for (double[] qtdPix : lotesPix){
            for (double pixSus : qtdPix){
                if (pixSus > valorLimite){
                    qtdPixMaiores++;
                }
            }
        }
        return qtdPixMaiores;
    }

    static double calcularMaiorPixCliente(String nome, double... valores){
        System.out.printf("Nome do cliente: %s\n", nome);

        if (valores.length == 0){
            return 0;
        }
        double maiorPix = valores[0];
        for (int i = 1; i < valores.length; i++){
            if (valores[i] > maiorPix){
                maiorPix = valores[i];
            }
        }
        return maiorPix;
    }
}
