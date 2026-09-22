package Matrizes;
import java.util.Scanner;

public class q4 {
    public static void inserirDados(int[][] m){
        Scanner input = new Scanner(System.in);
        for(int i = 0; i < m.length; i++){
            for(int j = 0; j < m[0].length; j++){
                m[i][j] = input.nextInt();
            }
        }
    }

    public static void imprimirMatriz(int[][] m){
        for(int i = 0; i < m.length; i++){
            for(int j = 0; j < m[0].length; j++){
                System.out.print(m[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static int[] maiorValor(int[][] m){
        int maior = m[0][0];
        int linha = 0, coluna = 0;
        for(int i = 0; i < m.length; i++){
            for(int j = 0; j < m[0].length; j++){
                if(m[i][j] > maior){
                    maior = m[i][j];
                    linha = i;
                    coluna = j;
                }
            }
        }
        return new int[]{maior, linha, coluna};
    }

    public static void main(String[] args){
        int[][] matriz = new int[4][4];
        inserirDados(matriz);
        imprimirMatriz(matriz);
        int[] r = maiorValor(matriz);
        System.out.printf("Maior: %d na linha %d, coluna %d\n", r[0], r[1], r[2]);
    }
}