import java.util.Scanner;
public class q12 {
    public static boolean existe(int[] v, int quantidade, int valor) {
        for (int i = 0; i < quantidade; i++) {
            if (v[i] == valor) return true;
        }
        return false;
    }
    public static void receberDiferentes(int[] v) {
        Scanner input = new Scanner(System.in);
        for (int i = 0; i < v.length; i++) {
            int valor;
            do {
                System.out.printf("Digite o %dº numero: ", i + 1);
                valor = input.nextInt();
                if (existe(v, i, valor)) {
                    System.out.println("Numero ja digitado, tente outro.");
                }
            } while (existe(v, i, valor));
            v[i] = valor;
        }
        input.close();
    }
    public static void imprimirVetor(int[] v) {
        System.out.print("Vetor final: ");
        for (int i = 0; i < v.length; i++) {
            System.out.printf("%d ", v[i]);
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int[] v = new int[10];
        receberDiferentes(v);
        imprimirVetor(v);
    }
}