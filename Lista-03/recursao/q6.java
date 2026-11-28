public class q6 {
    public static double somaInversos(int n) {
        if(n <= 1){
            return n;
        }
        return (1.0 / n) + somaInversos(n - 1);

    }
    public static void main(String[] args) {
        int n = 3;
        System.out.println(somaInversos(n));
    }    
}
