public class q9 {
    public static void preencherVetor(int[] v) {
        int n = 1;
        int i = 0;
        while (i < v.length) {
            if (n % 7 != 0 || n % 10 == 7) {
                v[i] = n;
                i++;
            }
            n++;
        }
    }

    public static void imprimirVetor(int[] v) {
        for (int i = 0; i < v.length; i++) {
            System.out.println(v[i]);
        }
    }

    public static void main(String[] args) {
        int[] vetor = new int[100];
        preencherVetor(vetor);
        imprimirVetor(vetor);
    }
}