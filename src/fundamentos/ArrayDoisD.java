package fundamentos;

public class ArrayDoisD {
    public static void main(String[] args){


        String[][] mantimentos = {{"Banana", "Uva", "Abacate"},
                                 {"Batata", "Cebola", "Cenoura"},
                                 {"Bife", "Frango", "Picanha", "Peixe"}};

        mantimentos[1][2] = "Manga";

        for (String[] comidas : mantimentos){
            for (String comida : comidas){
                System.out.print(comida + ", ");
            }
            System.out.println();
        }

    }
}
