import java.util.Scanner;
public class q4 {
    public static void digitarNomes(String[] nomes){
        Scanner input = new Scanner(System.in);
        for(int i = 0; i < nomes.length; i++){
            System.out.printf("Digite o %dº nome: ", i+1);
            nomes[i] = input.nextLine();
        }
        input.close();
    }

    public static String[] listaDecrescente(String[] nomes){
        return nomes;
    }
    public static void main(String[] args){
        String[] nomes = new String[15];

        digitarNomes(nomes);
        System.out.println("Lista iniciando do ultimo nome:");
        for(int i = nomes.length - 1; i >= 0; i--){
            System.out.println(listaDecrescente(nomes)[i]);
        }

    }
}
