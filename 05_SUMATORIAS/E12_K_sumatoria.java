/*
Descripcion: Se te pide que calcules la sumatoria de los primeros X múltiplos de K, módulo M.
Por ejemplo para X=3, K=6, M=1000, los primeros 3 múltiplos de K son: 6, 12 y 18 que suman 36 módulo 1000 es 36.
Entrada: Se te darán 3 números X (1 ≤ X ≤ 10000), K (1 ≤ K ≤ 100) y M (1 ≤ M ≤ 1000).
*/
import java.util.Scanner;

public class E12_K_sumatoria {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int X = leer.nextInt();
        int K = leer.nextInt();
        int M = leer.nextInt();
        int s = 0;
        int mod = 0;
        for (int i = 1; i <= X; i++) {
            s = s + (i * K);
            mod = s % M;
        }
        System.out.println(mod);
        leer.close();
    }
}

