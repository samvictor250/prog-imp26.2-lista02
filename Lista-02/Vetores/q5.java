import java.util.Scanner;
public class q5 {
    public static void digitarValores(int[] numeros){
        Scanner input = new Scanner(System.in);
        for(int i = 0; i < numeros.length; i++){
            System.out.printf("Digite o %dº valor: ", i+1);
            numeros[i] = input.nextInt();
        }
        input.close();
    }

    public static boolean valoresPares(int numero){
        return numero % 2 == 0;
    }

    public static void main(String[] args){
        int[] numeros = new int[20];
        digitarValores(numeros);
        System.out.println("Valores Impares: ");
        for(int i = 0; i < numeros.length; i++){
            if(valoresPares(numeros[i]) == false){
                System.out.print(numeros[i] + " ");
            }
        }
        System.out.println("\nValores Pares: ");
        for(int i = 0; i < numeros.length; i++){
            if(valoresPares(numeros[i])){
                System.out.print(numeros[i] + " ");
            }
        }
        System.out.println();
    }
}
