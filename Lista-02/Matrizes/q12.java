package Matrizes;
import java.util.Scanner;

public class q12 {
    public static void preencherMatriz(double[][] m, String nome){
        Scanner input = new Scanner(System.in);
        System.out.println("Matriz " + nome + ":");
        for(int i = 0; i < m.length; i++){
            for(int j = 0; j < m[0].length; j++){
                System.out.printf("Linha %d, Coluna %d: ", i+1, j+1);
                m[i][j] = input.nextDouble();
            }
        }
    }

    public static void imprimirMatriz(double[][] m){
        for(int i = 0; i < m.length; i++){
            for(int j = 0; j < m[0].length; j++){
                System.out.printf("%.1f ", m[i][j]);
            }
            System.out.println();
        }
    }

    public static double[][] somar(double[][] a, double[][] b){
        double[][] c = new double[2][2];
        for(int i = 0; i < 2; i++)
            for(int j = 0; j < 2; j++)
                c[i][j] = a[i][j] + b[i][j];
        return c;
    }

    public static double[][] subtrair(double[][] a, double[][] b){
        double[][] c = new double[2][2];
        for(int i = 0; i < 2; i++)
            for(int j = 0; j < 2; j++)
                c[i][j] = b[i][j] - a[i][j]; // segunda menos a primeira
        return c;
    }

    public static void adicionarConstante(double[][] a, double[][] b, double k){
        for(int i = 0; i < 2; i++){
            for(int j = 0; j < 2; j++){
                a[i][j] += k;
                b[i][j] += k;
            }
        }
    }

    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        double[][] a = new double[2][2];
        double[][] b = new double[2][2];

        preencherMatriz(a, "A");
        preencherMatriz(b, "B");

        System.out.println("\nMenu:");
        System.out.println("1 - Somar as duas matrizes");
        System.out.println("2 - Subtrair a primeira da segunda");
        System.out.println("3 - Adicionar constante as duas");
        System.out.println("4 - Imprimir as matrizes");
        System.out.print("Opcao: ");
        int op = input.nextInt();

        if(op == 1){
            double[][] c = somar(a, b);
            System.out.println("Soma:");
            imprimirMatriz(c);
        } else if(op == 2){
            double[][] c = subtrair(a, b);
            System.out.println("Subtracao:");
            imprimirMatriz(c);
        } else if(op == 3){
            System.out.print("Constante: ");
            double k = input.nextDouble();
            adicionarConstante(a, b, k);
            System.out.println("Matrizes apos adicionar " + k + ":");
            imprimirMatriz(a);
            imprimirMatriz(b);
        } else if(op == 4){
            System.out.println("Matriz A:");
            imprimirMatriz(a);
            System.out.println("Matriz B:");
            imprimirMatriz(b);
        } else {
            System.out.println("Opcao invalida");
        }
    }
}