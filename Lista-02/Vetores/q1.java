public class q1 {
    public static int[] criarVetor(){
        int[] A = new int[6];
        return A;
    }

    public static int[] atribuirValor(int[] A){
        int[] lista = {1,0,5,-2,-5,7};
        for(int i = 0; i < A.length; i+=1){
            A[i] = lista[i];
        }
        return A;
    }

    public static int somaVetor(int[] A){
        return A[0] + A[1] + A[5];
    }

    public static int[] modificarIndex(int[] A){
        A[4] = 100;
        return A;
    }

    public static void imprimirVetor(int[] A){
        for(int i = 0; i < A.length; i+=1){
            System.out.println(A[i] + " ");
        }
        System.out.println();
        System.out.print("Soma: " + somaVetor(A) + " ");
    }

    public static void main(String[] args){
        int[] A = criarVetor();
        atribuirValor(A);
        modificarIndex(A);
        imprimirVetor(A);
    }
}
