/**
 *
 * @author franc
 */
import java.util.Scanner;

public class EjercicioP9 {

    public static double calcularPromedio(double n1, double n2, double n3) {
        return (n1 + n2 + n3) / 3;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la primera nota: ");
        double n1 = sc.nextDouble();

        System.out.print("Ingrese la segunda nota: ");
        double n2 = sc.nextDouble();

        System.out.print("Ingrese la tercera nota: ");
        double n3 = sc.nextDouble();

        double promedio = calcularPromedio(n1, n2, n3);

        System.out.println("Promedio: " + promedio);

        if (promedio >= 7) {
            System.out.println("Aprobo");
        } else {
            System.out.println("Reprobo");
        }

        sc.close();
    }
}