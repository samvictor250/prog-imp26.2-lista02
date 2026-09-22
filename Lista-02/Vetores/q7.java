import java.util.Scanner;
public class q7 {
    public static void receberVetores(int[] primV, int[] segV){
        Scanner input = new Scanner(System.in); 
        for(int i = 0; i < primV.length; i++){
            System.out.println("Digite o primeiro vetor");
            primV[i] = input.nextInt();
            System.out.println("Digite o segundo vetor");
            segV[i] = input.nextInt();
        }
    }
    public static int[] intercalarValores(int[]primV, int[] segV, int[] tercV){
        int k = 0;
        for(int i = 0; i < primV.length; i++){
            tercV[k++] = primV[i];
            tercV[k++] = segV[i];
        }
        return tercV;
    }
    public static void main(String[] args){
        int[] primeiroV = new int[10];
        int[] segundoV = new int[10];
        int[] terceiroV = new int[20];
        receberVetores(primeiroV, segundoV);
        System.out.println("Vetor intercalado: ");
        intercalarValores(primeiroV, segundoV, terceiroV);
        for(int i = 0; i < terceiroV.length; i++){
            System.out.println(terceiroV[i]);
        }
    }
}
