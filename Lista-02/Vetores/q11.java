public class q11 {
    public static double media(double[] n){
        double soma = 0;
        for(int i = 0; i < n.length; i++){
            soma = n[i] + soma;
        }
        return soma/n.length;
    }
    public static double somatorio(double[] n){
        double media = media(n);
        double soma = 0;
        for(int i = 0; i < n.length; i++){
            soma += Math.pow(n[i] - media, 2);
        }
        return soma;
    }
    public static double desvioPadrao(double[] n){
        double somatorio = somatorio(n);
        return Math.sqrt(somatorio / (n.length - 1));
    }
    public static void main(String[] args){
        double[] numeros = {2, 4, 4, 4, 5, 5, 7, 9, 1, 3};
        System.out.println("Desvio padrão: " + desvioPadrao(numeros));
    }
}
