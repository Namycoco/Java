
package Ejercicios;

import java.util.InputMismatchException;
import java.util.Scanner;

public class EntradaDatos {

    // Devuelve un entero
    public static int pedirEntero(Scanner teclado, String mensaje) {

        int resultado = 0;
        boolean error;

        do {
            error = false;

            try {
                System.out.println(mensaje);
                resultado = teclado.nextInt();

            } catch (InputMismatchException ex2) {
                System.out.println("El valor introducido no es un entero");
                teclado.nextLine();
                error = true;

            } catch (IllegalStateException ex3) {
                System.out.println("La consola no está disponible");
                throw ex3;

            } catch (Exception ex4) {
                System.out.println("Error inesperado...");
                error = true;
            }

        } while (error);

        return resultado;
    }
}
