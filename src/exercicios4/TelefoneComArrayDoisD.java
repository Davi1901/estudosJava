package exercicios4;

public class TelefoneComArrayDoisD {
    public static void main(String[] args){
        char[][] telefone = {{'1', '2', '3'},
                             {'4', '5', '6'},
                             {'7', '8', '9'},
                             {'*', '0', '#'}};

        for (char[] fileira : telefone){
            for (char numero : fileira){
                System.out.print(numero + " ");
            }
            System.out.println();
        }
    }
}
