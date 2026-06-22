import java.util.Scanner;
public class Ejercicio10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingresa texto: ");
        String texto = sc.nextLine();

        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if ("aeiouAEIOU".indexOf(c) != -1) {
                System.out.println(c);
            }
        }
    }
}