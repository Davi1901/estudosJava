package exercicio5;

public class MapaAssentos {
    public static void main(String[] args){
        char[][] sala = {{'l', 'l', 'l', 'l'},
                         {'l', 'l', 'l', 'l'},
                         {'l', 'l', 'l', 'l'}};

        sala[0][2] = '0';
        sala[2][1] = '0';

        for (char[] fileira : sala){
            for (char cadeira : fileira){
                System.out.print(cadeira + " ");
            }
            System.out.println();
        }
    }

}
