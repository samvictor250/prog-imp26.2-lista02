import java.util.Scanner;

public class q3 {
    public static Scanner input = new Scanner(System.in);

    public static int[] BubbleSort(int[] v){
        int aux;
        for(int i = 0; i < v.length; i+=1){
            boolean troca = false;
            for(int j = 0; j < v.length - 1 - i; j +=1){
               if (v[j] < v[j+1]){
                troca = true;
                aux = v[j];
                v[j] = v[j+1];
                v[j+1] = aux;
               } 
            }
            if(!troca){
                break;
            }
        }
        return v;
    }   

    public static void main(String[] args){
        System.out.println("Quantos avaliaram o filme: ");
        int n = input.nextInt();
        
        int[] user = new int[n];
        
        for(int i = 0; i < user.length; i+=1){
            System.out.printf("Usuario %d nota:\n", i + 1);
            user[i] = input.nextInt();            
        }

        System.out.println("Avaliações ordenadas:");
        BubbleSort(user);
        for (int i = 0; i < user.length; i++) {
            System.out.printf("%d ", user[i]);
        }
        System.out.println();

        int melhor = user[0];
        int pior = user[user.length - 1];

        System.out.println("Melhor avaliacao: " + melhor);
        System.out.println("Pior avaliacao: " + pior);
        
    }
}
