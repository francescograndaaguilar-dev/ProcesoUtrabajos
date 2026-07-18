/**
 *
 * @author franc
 */
import java.util.Scanner;

public class EjercicioP10 {

    public static int mayor(int a, int b) {
        if (a > b) {
            return a;
        } else {
            return b;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el primer numero: ");
        int a = sc.nextInt();

        System.out.print("Ingrese el segundo numero: ");
        int b = sc.nextInt();

        int resultado = mayor(a, b);

        System.out.println("El numero mayor es: " + resultado);

        sc.close();
    }
}