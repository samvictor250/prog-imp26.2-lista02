import java.util.Scanner;
public class q8 {
    public static void receberValores(int[] primV, int[] segV){
        Scanner input = new Scanner(System.in); 
        for(int i = 0; i < primV.length; i+=1){
            System.out.println("Digite o primeiro vetor: ");
            primV[i] = input.nextInt();
        }
        for(int i = 0; i < segV.length; i+=1){
            System.out.println("Digite o segundo vetor: ");
            segV[i] = input.nextInt();
        }
    }
    public static int[] calcularPar(int[] primV, int[] tercV){
        for(int i = 0; i < primV.length; i+=1){
            if(i % 2 == 0) {
                tercV[i] = primV[i];
            } 
        }
        return tercV;
    }
    public static int[] calcularImpar(int[] segV, int[] tercV){
        for(int i = 0; i < segV.length; i++){
            if(i % 2 == 1){
                tercV[i] = segV[i];
            }
        }
        return tercV;
    }
    public static void main(String[] args){
        int[] primeiroV = new int[10];
        int[] segundoV = new int[10];    
        int[] terceiroV = new int[10];
        receberValores(primeiroV, segundoV);
        calcularPar(primeiroV, terceiroV);
        calcularImpar(segundoV, terceiroV);
        for(int i = 0; i < terceiroV.length; i++){
            System.out.println(terceiroV[i]);
        }
    }
}
