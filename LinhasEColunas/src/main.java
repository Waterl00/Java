import java.util.Scanner;

public class main {
    public static void main(String[] args){
        int linhas,colunas,i,j;
        char simbolo;

        Scanner entrada = new Scanner(System.in);

        System.out.println("Informe o número de linhas:");
        linhas = entrada.nextInt();
        System.out.println("Informe o numero de colunas:");
        colunas = entrada.nextInt();
        System.out.println("Informe um símbolo:");
        simbolo = entrada.next().charAt(0);

        for(i=0;i<linhas;i++){
            for(j=0;j<colunas;j++){
                System.out.print(simbolo);
            }
            System.out.println();
        }

        entrada.close();
    }
}
