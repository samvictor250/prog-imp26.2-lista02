package Matrizes;
import java.util.Scanner;
public class q1 {
    public static void preencherMatriz(int[][] m ){
        Scanner input = new Scanner(System.in);
        for(int i = 0; i < m.length; i++){
            for(int j = 0; j < m[0].length; j++){
                System.out.printf("Linha %d, Coluna %d: ", i+1, j+1);
                m[i][j] = input.nextInt();
            }
        }
        for(int i = 0; i < m.length; i++){
            for(int j = 0; j < m[0].length; j++){
                System.out.print(m[i][j] + " ");
            }
            System.out.println();
        }
    }
    public static void maioresQueDez(int[][] m){
        System.out.println("Valores maiores que 10:");
        int maiores = 0;
        for(int i = 0; i < m.length; i++){
            for(int j = 0; j < m[0].length; j++){
                if(m[i][j] > 10){
                    maiores+=1;
                }
            }
        }
        System.out.println(maiores + " numeros maiores que 10");
    }
    public static void main(String[] args){
        int[][] matriz = new int[4][4];
        preencherMatriz(matriz);
        maioresQueDez(matriz);
    }
}
