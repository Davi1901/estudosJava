package programacaoPOO.fundamentos;

public class Super {
    public static void main(String[] args){
        Pessoa pessoa1 = new Pessoa("Davi", "Bitencourt");
        Estudante estudante1 = new Estudante("Dexter", "Morgan", 3.25);
        Funcionario funcionario1 = new Funcionario("Brian", "Moser", 1500);

        funcionario1.mostrarSalario();
    }
}
