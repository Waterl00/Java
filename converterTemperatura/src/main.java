import java.util.Scanner;

public class main {
    public static void main(String[] args){
        double temp,novaTemp;
        String unidade;

        Scanner entr = new Scanner(System.in);

        System.out.printf("Informe a unidade, C para celcius e F para Fahrenheit:");
        unidade = entr.nextLine().toUpperCase();
        System.out.printf("Infome a temperatura:");
        temp = entr.nextDouble();

        if(unidade.equals("C")){
            novaTemp = ( (temp*9)/5 ) + 32;
            System.out.printf("Temperatura convertida:%f°%s",novaTemp,unidade);
        }else if(unidade.equals("F")){
            novaTemp = ( ( temp -32 ) * 5 ) / 9 ;
            System.out.printf("Temperatura convertida:%.2f°%s",novaTemp,unidade);
        }else {
            System.out.printf("Unidade não reconhecida!");
        }

        entr.close();
    }
}
