/*
Leer N numeros hasta que la suma de esos digitos sea multiplo de un numero X.
*/
import java.util.Scanner;

public class E06_multiplo5 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int X = leer.nextInt();
        int N = leer.nextInt();
        int sd = 0;
        while (N != 0) {
            int d = N % 10;
            N = N / 10;
            sd = sd + d;
        }
        while (sd % X != 0) {
            sd = 0;
            N = leer.nextInt();
            while (N != 0) {
                int d = N % 10;
                N = N / 10;
                sd = sd + d;
            }
        }
        System.out.println(sd + " es multiplo de " + X);
        leer.close();
    }
}
