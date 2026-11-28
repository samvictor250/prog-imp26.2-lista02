import java.util.Scanner;
public class q2 {
    public static Scanner input = new Scanner(System.in);

    public static double[] SelectionSort(double[] v){
        double aux;
        int menor;
        
        for(int i = 0; i < v.length - 1; i+=1){
            menor = i;
            for(int j = i + 1; j < v.length; j+=1){
                if(v[j] < v[menor]){
                    menor = j;
                }
            }
            aux = v[i];
            v[i] = v[menor];
            v[menor] = aux;

        }
        return v;
    }

    public static void main(String[] args){
        System.out.printf("Diga a quantidade de seções: \n");
        int s = input.nextInt();
        
        for(int i = 0; i < s; i+=1) {
            System.out.printf("\nDiga qual o tamanho da seção %d:\n", i+1);
            int n = input.nextInt(); 
            
            double[] precos = new double[n];
            
            System.out.println();
            for (int j = 0; j < precos.length; j++) {
                System.out.printf("Diga %dº preço da seção %d:\n", j + 1, i + 1);
                precos[j] = input.nextDouble();
            }
            System.out.println();
            
            System.out.printf("Precos ordenados da seção %d:\n", i+1);
            SelectionSort(precos);
            for (int j = 0; j < precos.length; j++) {
                System.out.printf("%.2f ", precos[j]);
            }
            System.out.println();

            double menor = precos[0];
            double maior = precos[precos.length-1];
            
            System.out.printf("Preço mais barato da seção %d: %.2f\n", i + 1, menor);
            System.out.printf("Preço mais caro da seção %d: %.2f\n", i + 1, maior);
            
        }
    }
}
