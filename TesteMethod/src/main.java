public class main {
    public static void main(String[] args){
        String nome = "Fulano";

        ola(nome);
        System.out.println( fatorial(3) );
        System.out.println( somatorio(100) );
        fibonacci(15);
    }
    static void ola(String name){
        System.out.println("Olá " + name +" !");
    }
    static int fatorial(int i){
        if(i<0){
            System.out.println("Erro, numero menor que zero.");
            return 0;
        } else if( i==0 || i == 1){
            return 1;
        } else {
            return i * fatorial(i-1 );
        }
    }
    static int somatorio(int i){
        if( i<1 ){
            return 0;
        }else if(i == 1){
            return 1;
        }else {
            return i + somatorio(i-1);
        }
    }
    static void fibonacci(int i){
        if (i<1){
            System.out.println("Erro, número informado muito baixo.");
        }else if(i == 1){
            System.out.println("0 1");
        }else {
            System.out.print("0 1");
            fibonacci(i-1,0,1);
        }
    }
    static void fibonacci(int i,int num1,int num2){
        if (i<1){
            System.out.println("Erro");
        }else if(i == 1){
            System.out.printf(" %d",num1+num2);
        }else {
            System.out.printf(" %d",num1+num2);
            fibonacci(i-1,num2,num1+num2);
        }
    }
}
