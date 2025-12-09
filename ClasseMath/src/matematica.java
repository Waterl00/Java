public class matematica {
    public static void main (String[] args){
        double result,positivo,aprox,num,num2,maximo,minimo;

        result = Math.pow(2,23);
        positivo = Math.abs(-11);
        aprox = Math.round(3.3333333);
        num = Math.ceil(3.00001);
        num2 = Math.floor(3.99999);
        maximo = Math.max(10,20);
        minimo = Math.min(2,20);

        System.out.println( Math.PI + " " + Math.E );
        System.out.print( result + " " + positivo + " " + aprox + " " + num + " " + num2 + " ");
        System.out.println( maximo + " " + minimo );
    }
}
