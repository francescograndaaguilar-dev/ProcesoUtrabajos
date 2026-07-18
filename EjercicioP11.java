/**
 *
 * @author franc
 */
import java.util.Scanner;

public class EjercicioP11 {

    public static boolean esPar(int numero) {
        return numero % 2 == 0;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese un numero: ");
        int numero = sc.nextInt();

        boolean resultado = esPar(numero);

        if (resultado) {
            System.out.println("El numero es par");
        } else {
            System.out.println("El numero es impar");
        }

        sc.close();
    }
}
