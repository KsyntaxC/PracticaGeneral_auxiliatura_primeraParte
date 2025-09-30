/* 
Juez Patito ID: 2169 Serie: 1 3 6 11 18 19 22 29 38 41 50 51 ... 
*/
import java.util.Scanner;

public class E09_sumPrimo {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int N = leer.nextInt();
        int n = 1;
        int p = 2;
        for (int i = 1; i <= N; i++) {
            System.out.print(n + " ");
            int primo = 0;
            while (primo == 0) {
                int sw = 1;
                for (int j = 2; j < p; j++) {
                    if (p % j == 0) {
                        sw = 0;
                    }
                }
                if (sw == 1) {
                    primo = p;
                }
                p = p + 1;
            }
            n = n + (primo % 10);
        }
        leer.close();
    }
}