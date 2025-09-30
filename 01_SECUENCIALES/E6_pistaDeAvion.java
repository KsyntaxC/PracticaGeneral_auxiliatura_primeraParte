/*
 * Dada la velocidad en metros por segundo de despegue de un avión y la aceleración en metros
 * por segundo se pide calcular el tamaño de la pista utilice la formula D = V
 * 2/2A.
 */
import java.util.Scanner;
public class E6_pistaDeAvion {
    public static void main(String[] args) {
        Scanner leer=new Scanner(System.in);
        System.out.println("Velocidad en metros por segundo: ");
        float V=leer.nextFloat();
        System.out.print("Aceleracion en metros por segundo: ");
        float A=leer.nextFloat();
        float D=(V*V)/(2*A);
        System.out.println("Tamaño de la pista: "+D);
        leer.close();
    }
}
