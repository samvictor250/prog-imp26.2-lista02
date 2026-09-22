package Matrizes;
import java.util.Scanner;

public class q14 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();

        for(int a = 0; a < n; a++){
            String nome = input.next();
            char[] presenca = new char[30];

            for(int i = 0; i < 30; i++){
                presenca[i] = input.next().charAt(0);
            }

            int faltas = 0;
            for(int i = 0; i < 30; i++){
                if(presenca[i] == 'F') faltas++;
            }

            if(faltas > 10){
                System.out.printf("%s - dias: ", nome);
                for(int i = 0; i < 30; i++){
                    if(presenca[i] == 'F'){
                        System.out.printf("%d ", i + 1);
                    }
                }
                System.out.println();
            }
        }
        input.close();
    }
}