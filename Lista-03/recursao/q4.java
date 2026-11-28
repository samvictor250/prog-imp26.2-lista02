public class q4 {
    public static boolean ehPrimo(int n, int divisor) {
        if (n == 1){
            return false;
        }if (divisor == n) {
            return true;
        } if (n % divisor == 0) {
            return false;
        }
        return ehPrimo(n, divisor + 1);
    }
    public static void main(String[] args) {
        int n = 5;
        int divisor = 2;
        System.out.println(ehPrimo(n, divisor));
    }    
}
