import java.util.Scanner;

public class main {
    public static void main (String[] args){
        double hipotenusa,a, b, raio, circumferencia, area, volume;

        Scanner entr = new Scanner(System.in);

        System.out.print("Informe o tamanho do lado A:");
        a = entr.nextDouble();
        System.out.print("Informe o tamanho do lado B:");
        b = entr.nextDouble();

        hipotenusa = Math.sqrt( Math.pow(a,2) + Math.pow(b,2) );
        System.out.println("A hipotenusa do triangulo retangulo de lados " + a + " e " + b + " é " + hipotenusa);

        System.out.print("Informe o raio do circulo/esfera em centímetros:");
        raio = entr.nextDouble();

        circumferencia = 2 * Math.PI * raio;
        area = Math.PI * raio * raio;
        volume = (4.0/3.0) * Math.PI * Math.pow(raio,3);
        System.out.println("A circumferencia do circulo é " + circumferencia +" cm");
        System.out.println("A área do circulo é " + area + " cm²" );
        System.out.println("E o volume de uma esfera com esse raio é " + volume + " cm³");

        entr.close();
    }
}
