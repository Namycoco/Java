
package fechas;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Scanner;

public class Ejercicio2 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // ==============================
        // 1. INTRODUCIR HORA POR TECLADO
        // ==============================

        System.out.println("Introduce hora: ");
        int hora = teclado.nextInt();

        System.out.println("Introduce minutos: ");
        int minutos = teclado.nextInt();

        LocalTime hora1 = LocalTime.of(hora, minutos);
        System.out.println("Hora introducida: " + hora1);


        // ==============================
        // 2. CONVERTIR STRING A LOCALTIME
        // ==============================

        String cadenahora = "15:30";
        LocalTime hora2 = LocalTime.parse(cadenahora);

        System.out.println("Hora convertida: " + hora2);


        // ==============================
        // 3. INTRODUCIR FECHA POR TECLADO
        // ==============================

        System.out.println("Introduce año: ");
        int año = teclado.nextInt();

        System.out.println("Introduce mes: ");
        int mes = teclado.nextInt();

        System.out.println("Introduce día: ");
        int dia = teclado.nextInt();

        LocalDate fecha1 = LocalDate.of(año, mes, dia);

        System.out.println("Fecha introducida: " + fecha1);


        // ==============================
        // 4. CREAR LOCALDATETIME CON OF
        // ==============================

        LocalDateTime ahora = LocalDateTime.of(año, mes, dia, hora, minutos);

        System.out.println(ahora);


        // ==============================
        // 5. COMBINAR LOCALDATE Y LOCALTIME
        // ==============================

        LocalDateTime ahora1 = LocalDateTime.of(fecha1, hora1);

        System.out.println("Fecha y hora introducidas: " + ahora1);


        // ==============================
        // 6. OBTENER FECHA Y HORA ACTUALES
        // ==============================

        LocalDateTime ahora2 = LocalDateTime.now();

        System.out.println("Fecha y hora actuales: " + ahora2);


        // ==============================
        // 7. CONVERTIR STRING A LOCALDATETIME
        // ==============================

        String cadenaFechaHora = "2025-12-02T19:54";
        LocalDateTime ahora3 = LocalDateTime.parse(cadenaFechaHora);


        teclado.close();
    }
}
