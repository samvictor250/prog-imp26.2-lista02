package Matrizes;
import java.util.Random;

public class q9 {
    public static void gerarCartela(int[][] cartela){
        Random rand = new Random();
        for(int i = 0; i < cartela.length; i++){
            for(int j = 0; j < cartela[0].length; j++){
                int n;
                boolean repetido;
                do {
                    n = rand.nextInt(100); // 0 a 99
                    repetido = false;
                    for(int a = 0; a < cartela.length; a++){
                        for(int b = 0; b < cartela[0].length; b++){
                            if(cartela[a][b] == n && (a < i || (a == i && b < j))){
                                repetido = true;
                            }
                        }
                    }
                } while(repetido);
                cartela[i][j] = n;
            }
        }
    }

    public static void imprimirCartela(int[][] cartela){
        for(int i = 0; i < cartela.length; i++){
            for(int j = 0; j < cartela[0].length; j++){
                System.out.printf("%02d ", cartela[i][j]);
            }
            System.out.println();
        }
    }

    public static void main(String[] args){
        int[][] cartela = new int[5][5];
        gerarCartela(cartela);
        imprimirCartela(cartela);
    }
}