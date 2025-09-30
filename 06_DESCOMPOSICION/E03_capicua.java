/*
 * Dado un numero n, verificar si este es un Numero Capicua o no.
 * Entrada: La entrada consiste en un numero n con mas de 2 digitos. Si el numero es Capicua
 * el resultado se mostrara en pantalla.
 */
import java.util.Scanner;

public class E03_capicua {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        System.out.print("n: ");
        int n = leer.nextInt();
        while (n < 10) {
            System.out.print("n: ");
            n = leer.nextInt();
        }
        int mo = n, nn = 0;
        while (mo > 0) {
            int d = mo % 10;
            mo = mo / 10;
            nn = nn * 10 + d;
        }
        System.out.println(nn);
        if (nn == n) {
            System.out.println("Es un número capicua");
        } else {
            System.out.println("No es un número capicua");
        }
        leer.close();
    }
}