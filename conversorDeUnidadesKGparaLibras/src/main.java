import java.util.Scanner;

public class main {
    public static void main(String[] args){
        int num;
        double peso, novoPeso;

        Scanner entrada = new Scanner(System.in);

        System.out.printf("Aperte 1 para converter Kg para libras e 2 para converter libras para Kg:");
        num = entrada.nextInt();
        if(num == 1){
            System.out.printf("Informe o peso em quilogramas:");
            peso = entrada.nextDouble();
            novoPeso = peso * 2.20462;
            System.out.printf("%f quilogramas são %f libras .",peso,novoPeso);
        }else if (num == 2){
            System.out.printf("Informe o peso em libras:");
            peso = entrada.nextDouble();
            novoPeso = peso * 0.453592;
            System.out.printf("%f libras são %f quilogramas.",peso,novoPeso);
        }else{
            System.out.printf("Código invalido!");
        }

        entrada.close();
    }
}
