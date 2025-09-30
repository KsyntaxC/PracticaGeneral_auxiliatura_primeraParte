/*
 * Para el calculo del cobro de un préstamo, se pide que para la cuantificación del pago se tome
 * en cuenta el dinero prestado, el interés anual y los años en los que la deuda se cancela.
 */
import java.util.Scanner;
public class E3_interes {
    public static void main(String[] args) {
        Scanner leer=new Scanner(System.in);
        System.out.print("Prestamo: ");
        int a=leer.nextInt();
        System.out.print("Interes: ");
        int b=leer.nextInt();
        System.out.print("Años: ");
        int c=leer.nextInt();
        float Cobro=a*(1+(b/100)*c);
        System.out.println("Cobro:"+Cobro);
        leer.close();
    }
}