public class q5 {
    public static int somaInteiros(int n) {
        if (n <= 1){
            return n;
        }
        return n + somaInteiros(n - 1);
    }
    public static void main(String[] args) {
        int n = 4;
        System.out.println(somaInteiros(n));
    }    
}
