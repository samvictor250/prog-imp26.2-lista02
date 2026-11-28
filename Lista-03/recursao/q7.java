public class q7 {
    public static int potencia(int x, int n) {
        if (n == 0) {
            return 1;
        }
        return x * potencia(x, n - 1);
    }
    public static void main(String[] args) {
        int base = 2;
        int expoente = 3;
        System.out.println(potencia(base, expoente));
    }    
}
