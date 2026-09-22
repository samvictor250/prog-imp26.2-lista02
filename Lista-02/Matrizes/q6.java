package Matrizes;

public class q6 {
    public static void gerarMatriz(int[][] m){
        for(int i = 0; i < m.length; i++){
            for(int j = 0; j < m[0].length; j++){
                if(i < j){
                    m[i][j] = 2*i + 7*j - 2;
                } else if(i == j){
                    m[i][j] = 3*(i*i) - 1;
                } else {
                    m[i][j] = 4*(i*i*i) - 5*(j*j) + 1;
                }
            }
        }
    }

    public static void imprimirMatriz(int[][] m){
        for(int i = 0; i < m.length; i++){
            for(int j = 0; j < m[0].length; j++){
                System.out.printf("%d ", m[i][j]);
            }
            System.out.println();
        }
    }

    public static void main(String[] args){
        int[][] matriz = new int[10][10];
        gerarMatriz(matriz);
        imprimirMatriz(matriz);
    }
}