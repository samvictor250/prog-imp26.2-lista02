import java.util.Scanner;

public class q2 {   
    public static void digitarNumeros(int[] numeros){
        Scanner input = new Scanner(System.in);
        for(int i = 0; i < 6; i++){
            System.out.printf("Digite o %dº numero: ", i+1);
            numeros[i] = input.nextInt();
        }
        input.close();
        
    }

    public static int[] imprimirLista(int[] numeros){
        return numeros;
    }
    
    public static void main(String[] args){ 
        int[] numeros = new int[6];
        
        digitarNumeros(numeros);
        System.out.println("Lista de numeros:");
        for(int i = 0; i < numeros.length; i++){
            System.out.println(imprimirLista(numeros)[i]);
        }
    }
}
