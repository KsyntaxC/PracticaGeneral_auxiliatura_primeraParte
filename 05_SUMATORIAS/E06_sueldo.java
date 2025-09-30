/*
Un albañil fue contratado para una obra. 
Realizar la obra le toma D días, y además se le paga cada día el doble de lo que le pagaron el día anterior. 
Si se sabe el total de días D que trabajó y también el sueldo total que cobró al final S, mostrar cuanto le pagaron el primer día.
*/
import java.util.Scanner;

public class E06_sueldo {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int D = leer.nextInt();
        int S = leer.nextInt();
        for (int i = 1; i <= D; i++) {
            S = S - (S / 2);
        }
        System.out.println("Sueldo primer dia: " + S + " bs.");
        leer.close();
    }
}
