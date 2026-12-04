/*
 * Objetivo: han pasado tantos dias, tantos meses y tantas fechas poner el formato
 * Documentacion  de la clase localDate
 * Pedir fecha (meses, dias y años)
 * calcula los dias transcurridos hasta la fecha de hoy.
 */

package fechas;

import java.time.LocalDate;
import java.time.Period;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class ejercicio1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);
		
		//Fecha introducida
		LocalDate fecha;
		
		System.out.println("Introduce una fecha (aaaa-mm-dd): ");
		String cadena = teclado.nextLine();
		
		fecha = LocalDate.parse(cadena);
		
		//Fecha HOY
		
		LocalDate fechaHoy = LocalDate.now();
		
		//Obtener la diferencia entre dos fechas: calcular cuánto tiempo ha pasado desde la fecha introducida hasta hoy.
		Period periodo = Period.between(fecha, fechaHoy);
		
		//Calcula el número total de días transcurridos entre las dos fechas.
		long totalDias = ChronoUnit.DAYS.between(fecha, fechaHoy);
		
		System.out.printf(
	            "Han pasado %d años, %d meses y %d días desde %s.%n",
	            periodo.getYears(),
	            periodo.getMonths(),
	            periodo.getDays(),
	            fecha
	        );

	        System.out.println("La fecha actual es: " + fechaHoy);

	        System.out.println("El total de días transcurridos es: " + totalDias);

	        teclado.close();
	        
	       
	}

}
