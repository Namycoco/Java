/*
 * Objetivo: Pedir fecha de nacimiento y averiguar el dia de la semana que nacio
 */
package fechas;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Scanner;

public class OperacionesFechas3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);
		
		LocalDate fecha;
		
		System.out.println("Introduce fecha de nacimiento(aaaa-mm-dd): ");
		 String cadena= teclado.nextLine();
		
		
		fecha = LocalDate.parse(cadena);
		
		System.out.println(fecha.getDayOfWeek());
		
		LocalTime hora1;
		System.out.println("Dame una hora: ");
		int hora = teclado.nextInt();
		
		System.out.println("Dame unos minutos: ");
		int minutos = teclado.nextInt();
		
		hora1 = LocalTime.of(hora, minutos);
		
		System.out.println(hora1);
		
		

	}

}
