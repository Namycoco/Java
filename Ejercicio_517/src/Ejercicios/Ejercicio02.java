/*
 * Objetivo: crear programa que compruebe cuantas veces ha caido un cumpleaños en un día de la semana
 * Autor: Noemi
 * Fecha: 16/12/2026
 */
package Ejercicios;


import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.Locale;
import java.util.Scanner;

public class Ejercicio02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);
		
		System.out.println("DIA DE CUMPLEAÑOS");
		System.out.println("__________________");
		
		
		
		// 1. - SOLICITAR AÑO DE NACIMIENTO
		
		int year=0;
		boolean validoYear= false;
		
	
		
		while (!validoYear) {
		
		
				year = EntradaDatos.pedirEntero(teclado, "Introduzca un año de nacimiento (1900-2023): ");
				
				if (year >= 1900 && year <= 2023) {
					validoYear = true;
				} else {
					System.out.printf("Año no válido.%n");
				}
	
		}
		
		System.out.printf("Año introducido correctamente: %d%n",year);
		
		// 2. SOLICITAR MES DE NACIMIENTO
		
		int mes=0;
		int diaMes;
		boolean validoMes = false;
		
		while (!validoMes) {
			
		
				mes = EntradaDatos.pedirEntero(teclado, "Introduce mes de nacimiento (1-12): ");
				
				switch (mes) {
				
					case 1: 
					case 3:
					case 5:
					case 7:
					case 8:
					case 10:
					case 12:
						diaMes = 31;
						validoMes =  true;
						break;
					case 4:
					case 6:
					case 9:
					case 11:
						diaMes = 30;
						validoMes = true;
						break;
					case 2:
						diaMes = 28;
						validoMes = true;
						break;
						
					default:
						System.out.printf("Mes no válido%n");
						break;
					}
				
				
				// 3. SOLICITAR DIA DE NACIMIENTO
				
				int dia=0;
				boolean validoDia = false;
				
				while (!validoDia) {
				
					dia = EntradaDatos.pedirEntero(teclado, "Introduce día de nacimiento (1-31): ");
					
					LocalDate fecha = LocalDate.of(year, mes, 1);
					
					diaMes= fecha.lengthOfMonth();
					
					if (dia >= 1 && dia <= diaMes) {
					    validoDia = true;
					} else {
		                System.out.printf("Día no válido.%n");
		                System.out.printf("El mes tiene %d dias.\n", diaMes);
		            }
		        }

		        System.out.printf("Día introducido correctamente: %d%n",dia);
		        
		        
		        // 4. MOSTRAR DIA DE LA SEMANA QUE CORRESPONDE A ESA FECHA Y NUMERO DE VECES QUE EL CUMPLEAÑOS HA CAIDO EN ESE DIA
		        
		        LocalDate fechaNacimiento = LocalDate.of(year, mes, dia);
		        
		        
		        String nombreDia = fechaNacimiento.getDayOfWeek()   //en esta linea consigue en enum el dia de la semana que cae tu dia de nacimiento
		                .getDisplayName(TextStyle.FULL, Locale.forLanguageTag("es-ES"));  // en esta linea convierte el inglés al español

		        System.out.printf("Tu cumpleaños fue: %s%n", nombreDia);		        
		        //crear contador para sumar 1 cada vez que encontremos un dia que coincida con el nacimiento
		        
		        int contador =0;
		        
		        // Comprobar con un bucle for en qué años tu cumpleaós ha cadído el mismo dia de la semana
		        
		        try {
		        	
		        
		        for (int i = year; i <= 2023; i++) {
		        	LocalDate fecha = LocalDate.of(i, mes, dia); // creamos una fecha para cada año
		        	if (fecha.getDayOfWeek() == fechaNacimiento.getDayOfWeek()) {
		        		contador++;
		        		//creamos el formato
		        		DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		        		System.out.println(fecha.format(formato));
		        	}
		        	
		        }
		        } catch (DateTimeException ex1) {
		        	System.out.println("Inválido no existe ese día en ese mes y ese año");
		        }
		        System.out.printf("Tu cumpleaños ha coincidido %d veces.", contador);

		    }
		
		
		}
}
