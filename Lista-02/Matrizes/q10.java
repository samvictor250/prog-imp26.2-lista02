package Matrizes;
import java.util.Scanner;

public class q10 {
    public static void preencherMatriz(int[][] m){
        Scanner input = new Scanner(System.in);
        for(int i = 0; i < m.length; i++){
            for(int j = 0; j < m[0].length; j++){
                System.out.printf("Linha %d, Coluna %d: ", i+1, j+1);
                m[i][j] = input.nextInt();
            }
        }
    }

    public static int[] somarColunas(int[][] m){
        int[] v = new int[m[0].length]; // um valor por coluna
        for(int j = 0; j < m[0].length; j++){
            for(int i = 0; i < m.length; i++){
                v[j] += m[i][j];
            }
        }
        return v;
    }

    public static void imprimirVetor(int[] v){
        for(int i = 0; i < v.length; i++){
            System.out.print(v[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args){
        int[][] matriz = new int[3][3];
        preencherMatriz(matriz);
        int[] somas = somarColunas(matriz);
        System.out.print("Somas das colunas: ");
        imprimirVetor(somas);
    }
}