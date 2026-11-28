public class q2 {
    public static String decimalParaBinario(int n) {
        if(n < 2) {
            return String.valueOf(n);
        }
        return decimalParaBinario(n / 2) + String.valueOf(n % 2);
    }
    public static void main(String[] args) {
        int decimal = 13;
        System.out.println(decimalParaBinario(decimal));
    }    
}
