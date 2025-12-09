public class main {
    public static void main(String[] args){
        String nome = "Fulano";
        //char carac = 'F';
        int age = 30, num1 =1,num3=23,num4=456,num5=7890;
        double altura = 1.85, num = ( 10000f / 3f ),num2 = -4.99;
        boolean isMan = true;

        System.out.printf("Olá %s, caractere: %c\n", nome, nome.charAt(0) );
        System.out.printf("Idade: %d, altura: %f, sexo masculino: %b\n", age, altura, isMan);
        System.out.printf("10000 / 3 = %,.3f...", num);// %.3f para mostrar até 3 casas decimais, sem ponto a cada mil.
        System.out.printf("\t %.2f %(.2f\n", num2, num2);//Parênteses depois do % para mostrar numeros negativos entre parênteses.
        System.out.printf("%04d\n%04d\n%04d\n%04d\n",num1,num3,num4,num5);
        System.out.printf("%4d\n%4d\n%4d\n%4d\n",num1,num3,num4,num5);
        System.out.printf("%-4dteste\n%-4dteste\n%-4dteste\n%-4dteste\n",num1,num3,num4,num5);
    }
}
