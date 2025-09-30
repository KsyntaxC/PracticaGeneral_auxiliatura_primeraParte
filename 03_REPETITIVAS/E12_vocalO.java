/**
 * ID: 2400 Estará? "O" No Estará? (Juez Patito)
 * Descripción: Dada una cadena con palabras separadas por al menos un espacio, mostrar las palabras que tienen al menos una vocal "o".
 * Entrada: Una línea con varias palabras (incluyendo espacios y comas).
 * Se garantiza que no hay una coma entre medio de los caracteres de una palabra, es decir "momen,tos" no ocurre.
 * Salida: Solo las "palabras" que cumplen la propiedad mencionada.
 */
import java.util.Scanner;

public class E12_vocalO {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        System.out.print("Introduce una cadena: ");
        String cad = leer.nextLine();
        int i = 0;
        while (i < cad.length()) {
            String p = "";
            int sw = 0;
            while (i < cad.length() && cad.charAt(i) != ' ' && cad.charAt(i) != ',') {
                p = p + cad.charAt(i);
                if (cad.charAt(i) == 'o' || cad.charAt(i) == 'O') {
                    sw = 1;
                }
                i = i + 1;
            }
            if (sw == 1) {
                System.out.println(p);
            }
            i = i + 1;
        }
        leer.close();
    }
}