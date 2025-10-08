public class Main {
    public static void main(String[] args) {

        int[][] arrWao = {
                {2, 5, 0, 1},
                {5, 1, 9, 5},
                {9, 5, 2, 8},
                {4, 0, 0, 4},
                {7, 5, 1, 2}
        };

        int suma = 0;

        for (int i = 0; i < arrWao.length; i++) {
            for (int j = 0; j < arrWao[i].length; j++) {
                if (i != j) {
                    suma += arrWao[i][j];
                }
            }
        }

        System.out.println("La suma sin la diagonal principal: " + suma);
    }
}
