package programacaoPOO.fundamentos.exerciciosPOO;

public class ContaBancariaArrayObjetoApp {
    public static void main(String[] args) {
        ContaBancariaArrayObjeto[] contas = {new ContaBancariaArrayObjeto(),
                new ContaBancariaArrayObjeto("Davi", 1001),
                new ContaBancariaArrayObjeto("Raphinha", 2500.0),
                new ContaBancariaArrayObjeto("Lamine Yamal", 1002, 4000.0),
                new ContaBancariaArrayObjeto("Dexter", 1003, 1500.0)};

        int qtdContasAtivas = 0;
        double somaTotal = 0;
        for (ContaBancariaArrayObjeto conta : contas) {
            if (conta.ativa) {
                conta.saldo += 500.0;
                qtdContasAtivas++;
            }
            somaTotal += conta.saldo;
            conta.exibirDados();
            System.out.println("--------------------");
        }
        System.out.println("Contas ativas: " + qtdContasAtivas);
        System.out.printf("Saldo total no banco: R$%.2f\n", somaTotal);
    }
}
