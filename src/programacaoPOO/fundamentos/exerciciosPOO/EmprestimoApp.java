package programacaoPOO.fundamentos.exerciciosPOO;

public class EmprestimoApp {
    public static void main(String[] args){
        Emprestimo emprestimo1 = new Emprestimo("Davi", 12000.0, 12);
        Emprestimo emprestimo2 = new Emprestimo("Lionel Messi", 5000.0, 2);

        emprestimo1.pagarParcelas(3);
        emprestimo1.pagarParcelas(0);
        emprestimo1.pagarParcelas(10);
        emprestimo1.exibirResumo();
        System.out.println("-----------------------");

        emprestimo2.pagarParcelas(2);
        emprestimo2.pagarParcelas(1);
        emprestimo2.exibirResumo();
    }
}
