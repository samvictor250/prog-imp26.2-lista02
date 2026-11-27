import java.util.Scanner;

public class q1 {
    public static Scanner input = new Scanner(System.in);
    
    public static int[] InsertionSort(int[] v){
        int i, j = 1;
        int aux = 0;
        while (j < v.length) {
            aux = v[j];
            i = j - 1;
            while ((i >= 0) && (v[i] > aux)) {
                v[i + 1] = v[i];
                i = i - 1;
            }
            v[i + 1] = aux;
            j = j + 1;
        } 
        return v;
    }
    public static double Mediana(int[] v) {
        double mediana;
        int meio = v.length / 2;
        if (v.length % 2 == 0) {
            return mediana = (v[v.length / 2 - 1] + v[v.length / 2]) / 2.0;
        } else {
            return mediana = (v[meio]);
        }
    }

    public static void main(String[] args) {
        System.out.println("Diga a quantidade de produtos: ");
        int p = input.nextInt();
        
        for (int i = 0; i < p; i++) {
            System.out.printf("Quantas vendas o produto %d teve:\n", i + 1);
            int n = input.nextInt();

            int[] vendas = new int[n];

            for (int j = 0; j < n; j++) {
                System.out.printf("Digite a %dª venda do produto %d:\n", j + 1, i + 1);
                vendas[j] = input.nextInt();
            }

            InsertionSort(vendas);

            System.out.printf("Vendas ordenadas do produto %d: ", i + 1);

            for (int j = 0; j < n; j++) {
                System.out.print(vendas[j] + " ");
            }

            System.out.println();

            double mediana = Mediana(vendas);

            System.out.printf("Mediana das vendas do produto %d: %.1f\n", i + 1, mediana);
        }
    }
}