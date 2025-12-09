import java.util.Random;

public class aleatorio {
    public static void main( String[] args ){
        int num = 0;
        double num2 = 0 ;
        boolean cara;

        Random aleato = new Random();

        num = aleato.nextInt(1,13) ;// incluí o primeiro número mas não o segundo.
        num2 = aleato.nextDouble();
        cara = aleato.nextBoolean();

        System.out.println(num);
        System.out.println(num2);
        if( cara ){
            System.out.println("Caiu cara na moeda.");
        }else{
            System.out.println("Caiu coroa na moeda.");
        }
    }
}
