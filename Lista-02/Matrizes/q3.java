package Matrizes;
import java.util.Scanner;
public class q3 {
    public static void preencherMatriz(int[][] m){
        Scanner input = new Scanner(System.in);
        for(int i = 0; i < m.length; i++){
            for(int j = 0; j < m[0].length; j++){
                System.out.printf("Linha %d, Coluna %d: ", j+1, i+1);
                m[i][j] = input.nextInt();
            }
        }
    }
    public static void produtoMatriz(int[][] m){
        for(int i = 0; i < m.length; i++){
            for(int j = 0; j < m[0].length; j++){
                m[i][j] = i * j;
                System.out.print(m[i][j] + " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args){
        int[][] matriz = new int[4][4];
        preencherMatriz(matriz);
        produtoMatriz(matriz);
    }
}
