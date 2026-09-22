package Matrizes;
import java.util.Scanner;

public class q7 {
    public static void preencherMatriz(int[][] m){
        Scanner input = new Scanner(System.in);
        for(int i = 0; i < m.length; i++){
            for(int j = 0; j < m[0].length; j++){
                System.out.printf("Linha %d, Coluna %d: ", i+1, j+1);
                m[i][j] = input.nextInt();
            }
        }
    }

    public static void calcularSomas(int[][] m){
        int acima = 0, abaixo = 0, principal = 0, secundaria = 0;

        for(int i = 0; i < m.length; i++){
            for(int j = 0; j < m[0].length; j++){
                if(i < j) acima += m[i][j];
                else if(i > j) abaixo += m[i][j];

                if(i == j) principal += m[i][j];
                if(i + j == m.length - 1) secundaria += m[i][j];
            }
        }

        System.out.println("Soma acima da diagonal principal: " + acima);
        System.out.println("Soma abaixo da diagonal principal: " + abaixo);
        System.out.println("Soma da diagonal principal: " + principal);
        System.out.println("Soma da diagonal secundaria: " + secundaria);
    }

    public static void main(String[] args){
        int[][] matriz = new int[3][3];
        preencherMatriz(matriz);
        calcularSomas(matriz);
    }
}