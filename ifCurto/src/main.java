public class main {
    public static void main(String[] args){
        double nota = 7;
        String passouOuNao = (nota >= 7) ? "Passou" : "Não passou";
        int num = 3;
        String par = ( num%2 == 0 ) ? String.format("%d é par",num) : String.format("%d é impar",num) ;
        boolean parOuImpar = ( num%2 == 0 ) ? true : false ;

        System.out.println(passouOuNao);
        System.out.printf("%d é par? %b\n",num,parOuImpar);
        System.out.print(par);
    }
}
