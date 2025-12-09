import java.util.Scanner;

public class main {
    public static void main(String[] args){
        double num1,num2,resultado = -1;
        char operacao;
        Scanner entrada = new Scanner(System.in);

        System.out.println("Informe uma operação(+,-,*,/,^):");
        operacao = entrada.next().charAt(0);//Só vai pegar o primeiro caractere digitado.

        if( operacao != '+' && operacao != '-' && operacao != '/' && operacao != '*' && operacao != '^' ){
            System.out.println("Operação não reconhecida");
        }else{
            System.out.println("Informe o primeiro número:");
            num1 = entrada.nextDouble();
            System.out.println("Informe o segundo número:");
            num2 = entrada.nextDouble();
            switch(operacao){
                case '+' -> resultado = num1 + num2;
                case '-' -> resultado = num1 - num2;
                case '*' -> resultado = num1 * num2;
                case '/' -> {
                    if(num2 == 0){
                        System.out.println("Erro! não se divide por zero!");
                    }else{
                        resultado = num1 / num2;
                    }
                }
                case '^' -> resultado = Math.pow(num1,num2);
                default -> System.out.println("Ocorreu um erro!");
            }
            System.out.printf("%f %c %f = %f",num1,operacao,num2,resultado);
        }

        entrada.close();
    }
}
