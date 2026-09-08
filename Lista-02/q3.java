import java.util.Scanner;
public class q3 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int[] numeros = new int[10];
        
        for(int i = 0; i < numeros.length; i++){
            System.out.printf("Digite o %dº valor: ", i+1);
            numeros[i] = input.nextInt();
        }
        input.close();

        System.out.println("Numeros pares da lista:");
        for(int i = 0; i < numeros.length; i++){
            if(numeros[i] % 2 == 0){
                System.out.printf("%d\n", numeros[i]);
            }
        }
    }
}
