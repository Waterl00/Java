import java.util.Scanner;

public class main {
    public static void main(String[] args){
        double inicial, rate, quantFinal;
        int vezesAno, anos;

        Scanner entr = new Scanner(System.in);

        System.out.print("Quanto dinheiro vai ser investido(em reais)?");
        inicial = entr.nextDouble();
        System.out.print("Quantos por cento vai render?");
        rate = ( entr.nextDouble() / 100 );
        System.out.print("Quantas vezes por ano vai render?");
        vezesAno = entr.nextInt();
        System.out.print("Calcular quantos anos de rendimento?");
        anos = entr.nextInt();

        quantFinal = inicial * Math.pow(1 + ( rate / vezesAno ) , vezesAno * anos) ;
        System.out.printf("%.2f reais virou %.2f Reais após %d anos", inicial, quantFinal, anos);

        entr.close();
    }
}
