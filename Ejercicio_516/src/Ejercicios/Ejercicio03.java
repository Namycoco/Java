/*
 * Objetivo: horario de clases
 * Autor: Noemi
 * Fecha: 11/12/2026
 */
package Ejercicios;

import java.time.DateTimeException;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.InputMismatchException;
import java.util.Scanner;



public class Ejercicio03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);
		
		
		// 1. CREAR EL PRIMER OBJETO DE LA CLASE LocalTime CON LA HORA DE INICIO DE LAS CLASES, A LAS 8:00

		LocalTime inicio;
		
		try {
			inicio = LocalTime.of(8, 0);
		} catch (DateTimeException ex1) {
			System.out.printf("Error: ", ex1.getMessage());
			inicio = LocalTime.of(0, 0);
		}
		
		
		// 2. LECTURA DE TECLADO DE UNA HORA
		
		// 2.1 SOLICITAR HORA 
		
		int hora;
		
		do {
		    try {
		        System.out.printf("Introduce la hora (0-23): ");
		        hora = teclado.nextInt();

		    } catch (InputMismatchException ex1) {
		        System.out.printf("Debes introducir un número entero %s%n", ex1.getMessage());
		        teclado.next();
		        hora = -1;  //forzar q vuelva a pedir la hora
		    }

		} while (hora < 0 || hora > 23);
		
		
		int minutos;

		do {
		    try {
		        System.out.printf("Introduce los minutos (0-59): ");
		        minutos = teclado.nextInt();

		    } catch (InputMismatchException ex1) {
		        System.out.printf("Debes introducir un número entero %s%n", ex1.getMessage());
		        teclado.next();
		        minutos = -1;  //forzar que vuelva a pedir minutos
		    }

		} while (minutos < 0 || minutos > 59);
		
		
		// 3. CREACION DE UN SEGUNDO OBJETO DE LA CLASE LocalTime.
		
		LocalTime HoraMinutos = LocalTime.of(hora, minutos);
		
		
		// 4.  OBTENER EL RANGO EN EL QUE SE ENCUENTRA LA HORA INTRODUCIDA
		
		LocalTime programacion =  LocalTime.of(10, 0);
		
		LocalTime sistemasInformaticos = LocalTime.of(12, 0);
		
		LocalTime entornosDesarrollo = LocalTime.of(14, 0);
		
		// Variables para guardar los minutos

        long minutosFaltan = 0;
        long minutosTranscurridos = 0;
		
		

		// 4.1 NO HAN COMENZADO LA CLASES
		
		if (HoraMinutos.isBefore(inicio)) {
			
			
			minutosFaltan = ChronoUnit.MINUTES.between(HoraMinutos, inicio);
			
			
			
			// 4.2 CLASE DE PROGRAMACION
		} else if (HoraMinutos.isBefore(programacion)) {
			System.out.printf("Estamos en clase de Programación%n");
			
			// 4.2 CLASE DE SISTEMAS INFORMATICOS
		} else if (HoraMinutos.isBefore(sistemasInformaticos)) {
			System.out.printf("Estamos en clase de Sistemas Informáticos%n");
			
			// 4.3 CLASE DE ENTORNO DE DESARROLLO
		} else if (HoraMinutos.isBefore(entornosDesarrollo)) {
			System.out.printf("Estamos en Entorno de Desarrollo%n");
		} else {
			
			
			minutosTranscurridos = ChronoUnit.MINUTES.between(entornosDesarrollo, HoraMinutos);
			
			
		}
		

		// 5. MOSTRAR POR PANTALLA:
		
		// 5. 1 HORA INTRODUCIDA:
		System.out.printf("\n********************************************");
		System.out.printf("\nLa hora introducida es: %s%n", HoraMinutos);
		System.out.printf("\n********************************************\n");
		
		// 5.2 CASO FUERA DE LA CLASE
		
		if (HoraMinutos.isBefore(inicio)) {
			System.out.printf("Faltan %d minutos para comenzar las clases%n", minutosFaltan);
			} else if (HoraMinutos.isAfter(entornosDesarrollo)) {
				System.out.printf("Han transcurrido %d minutos desde que finalizaron las clases %n", minutosTranscurridos);
				
			}
			
		
		teclado.close();
		
		
		
		
		
	}
	

}

