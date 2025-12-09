import java.util.Scanner;

public class main {
    public static void main(String[] args){
        String email, nome, dominio;//O só vai incluir até o numero anterior do numero final.

        Scanner entr = new Scanner(System.in);

        System.out.print("Informe seu e-mail:");
        email = entr.nextLine();
        if( email.contains("@") ){
            nome = email.substring( 0,email.indexOf('@') );
            dominio = email.substring( email.indexOf('@') +1 );

            System.out.printf("Nome:%s dominio do email:%s",nome,dominio);
        }else{
            System.out.printf("Dominio invalido! Está faltando o simbolo @");
        }

        entr.close();
    }
}
