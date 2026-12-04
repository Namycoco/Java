package fechas;

import java.time.LocalDate;
import java.util.Scanner;

public class OperacionesFechas2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);

		
		
		//Opción 2: Generar objetos a partir de String
		LocalDate fecha2;
				
		System.out.println("Dame una fecha (aaaa-mm-dd)");
		String cadena = teclado.nextLine();
		fecha2 = LocalDate.parse(cadena);
		System.out.println(fecha2);
		
		LocalDate fecha3;
		fecha3 = fecha2.plusMonths(3);  //este método añade un número de meses
		System.out.println(fecha3);
		
		LocalDate fechaHoy = LocalDate.now();  //Este método te muestra la fecha actual del sistema
		System.out.println(fechaHoy);
		
		
		
	}

}
