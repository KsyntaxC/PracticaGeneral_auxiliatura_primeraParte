/**
 * Verificar si un número es perfecto. Un número es perfecto cuando la suma de los divisores desde 1 hasta n-1 es igual al mismo número.
 * Por último pero no menos importante mostrar sus divisores de la siguiente forma: x = d₁ + d₂ + ... + dₙ siendo dᵢ los divisores de n y x la suma de los divisores.
 */
import java.util.Scanner;

public class E3_numeroPerfecto {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        System.out.print("Intro x: ");
        int x = leer.nextInt();
        int s = 0;
        for (int i = 1; i < x; i++) {
            if (x % i == 0) {
                s = s + i;
            }
        }
        if (s == x) {
            System.out.println("Es perfecto");
        } else {
            System.out.println("No es perfecto");
        }
        System.out.print(x + " = ");
        for (int d = x - 1; d > 0; d--) {
            if (x % d == 0) {
                System.out.print(d + " + ");
            }
        }
        leer.close();
    }
}
