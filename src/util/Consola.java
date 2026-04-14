package util;

import java.util.Scanner;

/**
 * Clase utilitaria que provee una instancia única de Scanner
 * para toda la aplicación (patrón Singleton simple).
 * Evita tener múltiples instancias de Scanner abiertas.
 */
public class Consola {

    private static final Scanner scanner = new Scanner(System.in);

    // Constructor privado: no se puede instanciar
    private Consola() {}

    /**
     * Lee una línea de texto ingresada por el usuario.
     */
    public static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine().trim();
    }

    /**
     * Lee un número entero con validación y manejo de errores.
     * @return el entero ingresado, o -1 si la entrada fue inválida.
     */
    public static int leerEntero(String mensaje) {
        System.out.print(mensaje);
        try {
            int valor = Integer.parseInt(scanner.nextLine().trim());
            return valor;
        } catch (NumberFormatException e) {
            System.out.println("  ⚠ Entrada inválida. Debe ingresar un número entero.");
            return -1;
        }
    }

    /**
     * Lee un número entero dentro de un rango válido.
     * Repite la solicitud hasta que el valor sea correcto.
     */
    public static int leerEnteroEnRango(String mensaje, int min, int max) {
        int valor;
        do {
            valor = leerEntero(mensaje);
            if (valor < min || valor > max) {
                System.out.println("  ⚠ Ingrese un número entre " + min + " y " + max + ".");
            }
        } while (valor < min || valor > max);
        return valor;
    }

    /**
     * Cierra el Scanner al finalizar la aplicación.
     */
    public static void cerrar() {
        scanner.close();
    }
}
