import java.util.Scanner;

public class main {
    public static void main(String[] args){
        String dia;
        Scanner entrada = new Scanner(System.in);

        System.out.print("Informe o dia da semana:");
        dia = entrada.nextLine();

        switch(dia){
            case "Segunda","Terça","Quarta","Quinta","Sexta" ->
                System.out.print("É um dia da semana.");
            case "Sábado","Domingo" ->
                System.out.print("É final de semana!");
            default -> System.out.print("Dia não reconhecido.");
        }

        entrada.close();
    }
}
