public class q10 {
    public static void receberDados(int[] x, int[] y){
        for(int i = 0; i < x.length; i++){
            x[i] = i+1;
            y[i] = i+3;
        }
    }
    public static void somaVetores(int[] x, int[] y, int[] op){
        System.out.println("+++ SOMA +++");
        for(int i = 0; i < x.length; i+=1){
            op[i] = x[i] + y[i]; 
            System.out.println(op[i]);
        }
    }
    public static void produtoVetores(int[] x, int[] y, int[] op){
        System.out.println("+++ PRODUTO +++");
        for(int i = 0; i < x.length; i+=1){
            op[i] = x[i] * y[i];
            System.out.println(op[i]);
        }
    }
    public static void diferencaVetores(int[] x, int[] y, int[] op){
        System.out.println("+++ DIFERENÇA +++");
        for(int i = 0; i < x.length; i++){
            boolean achou = false;
            for(int j = 0; j < y.length; j++){
                if(x[i] == y[j]){
                    achou = true;
                    break;
                }
            }
            if(!achou){
                op[i] = x[i];
                System.out.println(op[i]);
            }
        }
    }
    public static void intersecaoVetores(int[] x, int[] y, int[] op){
        System.out.println("+++ INTERSECÃO +++");
        for (int i = 0; i < x.length; i++){
            for(int j = 0; j < x.length; j++){
                if(x[i] == y[j]){
                    op[i] = x[i];
                    System.out.println(op[i]);
                }
            }
        }
    }
    public static void uniaoVetores(int[] x, int[] y, int[] op){
        System.out.println("+++ UNIÃO +++");
        int k = 0;
        for (int i = 0; i < x.length; i++){
            op[k++] = x[i];
        }
        for (int j = 0; j < y.length; j++){
            boolean existe = false;
            for (int i = 0; i < x.length; i++){
                if (y[j] == x[i]){
                    existe = true;
                    break;
                }
            }
            if (!existe){
                op[k++] = y[j];
            }
        }
        for (int i = 0; i < k; i++){
            System.out.println(op[i]);
        }
    }
    public static void main(String[] args){
        int[] x = new int[5];
        int[] y = new int[5];
        int[] operacoes = new int[10];
        receberDados(x, y);
        somaVetores(x, y, operacoes);
        produtoVetores(x, y, operacoes);
        diferencaVetores(x, y, operacoes);
        intersecaoVetores(x, y, operacoes);
        uniaoVetores(x, y, operacoes);
    }
}
