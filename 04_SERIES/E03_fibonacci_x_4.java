/*
 * Serie: 1, 2, 3, 4, 10, 19, 36, 69, 134, 258, 497 ...
 */
import java.util.Scanner;

public class E03_fibonacci_x_4 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int N = leer.nextInt();
        int a = 0, b = 1, c = 2, d = -2, s = a + b + c + d;
        for (int i = 0; i < N; i++) {
            System.out.print(s + ", ");
            a = b;
            b = c;
            c = d;
            d = s;
            s = a + b + c + d;
        }
    }
}
