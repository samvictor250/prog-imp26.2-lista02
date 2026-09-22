package Matrizes;
import java.util.Scanner;

public class q11 {
    public static void preencherMatriz(int[][] m){
        Scanner input = new Scanner(System.in);
        for(int i = 0; i < m.length; i++){
            System.out.printf("Aluno %d\n", i+1);
            System.out.print("Matricula: ");
            m[i][0] = input.nextInt();
            System.out.print("Media das provas: ");
            m[i][1] = input.nextInt();
            System.out.print("Media dos trabalhos: ");
            m[i][2] = input.nextInt();
            m[i][3] = m[i][1] + m[i][2]; // nota final
        }
    }

    public static int matriculaMaiorNota(int[][] m){
        int maiorNota = m[0][3];
        int matricula = m[0][0];
        for(int i = 1; i < m.length; i++){
            if(m[i][3] > maiorNota){
                maiorNota = m[i][3];
                matricula = m[i][0];
            }
        }
        return matricula;
    }

    public static double mediaNotasFinais(int[][] m){
        int soma = 0;
        for(int i = 0; i < m.length; i++){
            soma += m[i][3];
        }
        return (double) soma / m.length;
    }

    public static void main(String[] args){
        int[][] alunos = new int[5][4];
        preencherMatriz(alunos);
        System.out.printf("Matricula com maior nota final: %d\n", matriculaMaiorNota(alunos));
        System.out.printf("Media das notas finais: %.2f\n", mediaNotasFinais(alunos));
    }
}