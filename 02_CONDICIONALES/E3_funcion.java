/**
 * Para un entero positivo N se define una función f(N) = - 1 + 2 - 3 + 4 - 5 + 6 - 7 + ... + N * (-1)^N
 * Entrada: La entrada consiste en un único número a, que es la función a evaluar.
 */
import java.util.Scanner;

public class E3_funcion {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        System.out.print("N: ");
        int N = leer.nextInt();
        while (N < 0) {
            System.out.println("N debe ser positivo");
            System.out.print("N: ");
            N = leer.nextInt();
        }
        int s = 0;
        for (int i = 1; i <= N; i++) {
            if (i % 2 == 0) {
                s = s + i;
            } else {
                s = s - i;
            }
        }
        System.out.println(s);
        leer.close();
    }
}