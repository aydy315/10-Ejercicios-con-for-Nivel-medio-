import java.util.Scanner;
public class Ejercicio6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingresa un número: ");
        int num = sc.nextInt();
        int invertido = 0;
        for (; num != 0; num /= 10) {
            int digito = num % 10;
            invertido = invertido * 10 + digito;
        }
        System.out.println("Invertido: " + invertido);
    }
}
