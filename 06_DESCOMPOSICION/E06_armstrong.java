/*
Dado (n) números enteros determinar si los números introducidos son números de Armstrong. 
Un número de Armstrong es un número que es la sumatoria de sus dígitos elevado a la cantidad de dígitos del número.
Ejemplo: 153 tiene 3 dígitos y es un número de Armstrong dado que: (153 = 1^3 + 5^3 + 3^3)
Entrada: La entrada consiste en un entero (n) la cantidad de casos de prueba, las siguientes (n) líneas contienen un entero (x), al cual se probará la condición dada.
Salida: Un mensaje indicando si el número es o no un número de Armstrong.
*/
import java.util.Scanner;

public class E06_armstrong {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int n = leer.nextInt();
        for (int i = 1; i <= n; i++) {
            int x = leer.nextInt();
            int s = 0;
            int aux = x;
            int cd = (int)(Math.log10(x) + 1);
            while (aux > 0) {
                int d = aux % 10;
                aux = aux / 10;
                s = s + (int)Math.pow(d, cd);
            }
            if (x == s) {
                System.out.println("Es un número de Armstrong");
            } else {
                System.out.println("No es un número de Armstrong");
            }
        }
        leer.close();
    }
}
