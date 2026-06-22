import java.util.Scanner;
public class Ejercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingresa N: ");
        int N = sc.nextInt();
        int contador = 0;

        for (int i = 1; i <= N; i++) {
            if (i % 3 == 0) {
                contador++;
            }
        }
        System.out.println("Cantidad: " + contador);
    }
}
