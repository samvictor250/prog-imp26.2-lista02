package Matrizes;
public class q2 {
    public static void diagonalPrincipal(int[][] m){
        for(int i = 0; i < m.length; i++){
            for(int j = 0; j < m[0].length; j++){
                if(i - j == 0){
                    m[i][j] = 1;
                }
                System.out.print(m[i][j] + " ");
            }
            System.out.println(); 
        }
    }
    public static void main(String[] args){
        int[][] matriz = new int[5][5];
        diagonalPrincipal(matriz);
    }
}
