import java.util.Random;
import java.util.Scanner;

public class main {
    public static void main(String[] args){
        int num,tentativa,max,min;

        Random aleatorio = new Random();
        Scanner entrada = new Scanner(System.in);

        System.out.printf("Informe um número:");
        min = entrada.nextInt();
        System.out.printf("Informe um número maior que o anterior:");
        max = entrada.nextInt();

        while( max <= ( min +1 ) ){
            System.out.printf("Número muito pequeno, informe um número maior:");
            max = entrada.nextInt();
        }

        num = aleatorio.nextInt(min,max+1);

        do{
            System.out.printf("Adivinhe um número de %d a %d:",min,max);
            tentativa = entrada.nextInt();
            if(tentativa < num){
                System.out.printf("%d é menor que no número!\n",tentativa);
            }else if (tentativa > num){
                System.out.printf("%d é maior que o número!\n",tentativa);
            }
            System.out.println( (tentativa == num) ? "Acertou!" : "Tente novamente" );
        }while( tentativa != num );

        entrada.close();
    }
}
