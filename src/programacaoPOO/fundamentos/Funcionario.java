package programacaoPOO.fundamentos;

public class Funcionario extends Pessoa{

    int salario;

    Funcionario(String primeiro, String ultimo, int salario) {
        super(primeiro, ultimo);
        this.salario = salario;
    }
        void mostrarSalario(){
            System.out.println(this.primeiro + " tem o salário de: R$" + this.salario);
        }

    }

