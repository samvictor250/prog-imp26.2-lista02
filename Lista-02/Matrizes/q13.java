package Matrizes;
import java.util.Scanner;

public class q13 {
    public static void inicializarTeatro(int[][] t){
        for(int i = 0; i < t.length; i++){
            for(int j = 0; j < t[0].length; j++){
                t[i][j] = -1; // -1 = poltrona vazia
            }
        }
    }

    public static void venderPoltronas(int[][] t, int compras){
        Scanner input = new Scanner(System.in);
        for(int n = 0; n < compras; n++){
            int fila = input.nextInt();
            int coluna = input.nextInt();

            if(t[fila][coluna] == -1){
                t[fila][coluna] = 1; // 1 = vendida
            } else {
                System.out.println("Poltrona ja foi vendida");
            }
        }
    }

    public static void imprimirTeatro(int[][] t){
        for(int i = 0; i < t.length; i++){
            for(int j = 0; j < t[0].length; j++){
                System.out.print(t[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int[][] teatro = new int[10][10];
        inicializarTeatro(teatro);

        int compras = input.nextInt();
        venderPoltronas(teatro, compras);
        imprimirTeatro(teatro);
    }
}