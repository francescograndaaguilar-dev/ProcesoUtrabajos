/**
 *
 * @author franc
 */
public class EjercicioP6 {

    public static int obtenerNumero() {
        return (int) (Math.random() * 100) + 1;
    }

    public static void main(String[] args) {

        int numero = obtenerNumero();

        System.out.println("Numero aleatorio: " + numero);
    }
}