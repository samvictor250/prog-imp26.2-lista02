package Matrizes;
import java.util.Scanner;

public class q5 {
    public static void preencherMatriz(int[][] m){
        Scanner input = new Scanner(System.in);
        for(int i = 0; i < m.length; i++){
            for(int j = 0; j < m[0].length; j++){
                System.out.printf("Linha %d, Coluna %d: ", i+1, j+1);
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

    public static void buscaSequencial(int[][] m, int x){
        boolean achou = false;
        for(int i = 0; i < m.length; i++){
            for(int j = 0; j < m[0].length; j++){
                if(m[i][j] == x){
                    System.out.printf("Encontrado em [%d][%d]\n", i, j);
                    achou = true;
                }
            }
        }
        if(!achou){
            System.out.println("Nao encontrado");
        }
    }

    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int[][] matriz = new int[5][5];
        preencherMatriz(matriz);
        imprimirMatriz(matriz);
        System.out.print("Valor para buscar: ");
        int x = input.nextInt();
        buscaSequencial(matriz, x);
    }
}