import java.util.Scanner;
public class q3 {
    public static void digitarValores(int[] numeros){
        Scanner input = new Scanner(System.in);
        for(int i = 0; i < numeros.length; i++){
            System.out.printf("Digite o %dº valor: ", i+1);
            numeros[i] = input.nextInt();
        }
        input.close();
    }
    
    public static boolean filtroPar(int numero){
        return numero % 2 == 0;
    }

    public static void main(String[] args){
        int[] numeros = new int[10];

        digitarValores(numeros);
        System.out.println("Numeros pares da lista:");
        for(int i = 0; i < numeros.length; i++){
            if(filtroPar(numeros[i])){
                System.out.println(numeros[i]);
            }
        }
    }
}
