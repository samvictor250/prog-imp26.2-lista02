package Matrizes;
import java.util.Random;

public class q8 {
    public static void gerarMatriz(int[][] m){
        Random rand = new Random();
        for(int i = 0; i < m.length; i++){
            for(int j = 0; j < m[0].length; j++){
                m[i][j] = rand.nextInt(20) + 1; // 1 a 20
            }
        }
    }

    public static int[][] transformarTriangular(int[][] m){
        int[][] triangular = new int[4][4];
        for(int i = 0; i < m.length; i++){
            for(int j = 0; j < m[0].length; j++){
                if(i >= j) triangular[i][j] = m[i][j];
                else triangular[i][j] = 0;
            }
        }
        return triangular;
    }

    public static void imprimirMatriz(int[][] m){
        for(int i = 0; i < m.length; i++){
            for(int j = 0; j < m[0].length; j++){
                System.out.printf("%2d ", m[i][j]);
            }
            System.out.println();
        }
    }

    public static void main(String[] args){
        int[][] matriz = new int[4][4];
        gerarMatriz(matriz);
        System.out.println("Matriz original:");
        imprimirMatriz(matriz);

        int[][] triangular = transformarTriangular(matriz);
        System.out.println("Matriz triangular inferior:");
        imprimirMatriz(triangular);
    }
}