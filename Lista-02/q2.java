import java.util.Scanner;

public class q2 {   
    public static void main(String[] args){ 
        Scanner input = new Scanner(System.in);
        int[] numeros = new int[6];

        for(int i = 0; i < 6; i++){
            System.out.printf("Digite o %dº numero: ", i+1);
            numeros[i] = input.nextInt();
        }
        input.close();

        System.out.print("Lista de numeros:\n");
        for(int i = 0; i < 6; i++){
            System.out.printf("%d\n", numeros[i]);
        }
    }
}
