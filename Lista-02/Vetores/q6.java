import java.util.Scanner;
public class q6 {
    public static void receberNomeIdade(String[][] p){
        Scanner input = new Scanner(System.in);
        for(int i = 0; i < p.length; i++){
            System.out.println("Digite seu nome: ");
            p[i][0] = input.next();
            System.out.printf("%s digite sua idade: ", p[i][0]);
            p[i][1] = String.valueOf(input.nextInt());

        }
    }
    public static double mediaIdade(String[][] p){
        int soma = 0;
        for(int i = 0; i < p.length; i++){
            soma = soma + Integer.parseInt(p[i][1]);
        }
        return (double) soma / p.length;
    }
    public static void acimaMedia(String[][] p){
        for(int i = 0; i < p.length; i++){
            if(Integer.parseInt(p[i][1]) > mediaIdade(p)){
                System.out.println("Pessoas com idade acima da media: " + p[i][0]);
            }
        }
    }
    public static void main(String[] args){
        String[][] pessoas = new String[20][2];
        receberNomeIdade(pessoas);
        System.out.println("Idade media: " + mediaIdade(pessoas));
        acimaMedia(pessoas);
    }
}
