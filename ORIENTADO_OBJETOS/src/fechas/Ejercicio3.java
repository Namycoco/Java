/*
 * Objetivo: calcular horas, minutos y segundos entre la actual y la introducida
 */
package fechas;

import java.time.Duration;
import java.time.LocalTime;
import java.time.Period;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class Ejercicio3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado=new Scanner(System.in);
		
		//tiempo introducido
		
		LocalTime tiempo;
		
		System.out.println("Introduce hora: ");
		int hora = teclado.nextInt();
		
		System.out.println("Introduce minutos: ");
		int minutos = teclado.nextInt();
		
		System.out.println("Introduce segundos: ");
		int segundos = teclado.nextInt();
		
		
		
		tiempo = LocalTime.of(hora, minutos, segundos);
		
		System.out.println(tiempo);
		
		// HOY:
		
		LocalTime tiempoHoy = LocalTime.now();
		
		
		Duration duracion = Duration.between(tiempo, tiempoHoy);
		
		System.out.println(duracion);
		System.out.printf("Han pasado %d horas, %d minutos y %d segundos desde %s.%n",
			    duracion.toHours(),
			    duracion.toMinutes() % 60,
			    duracion.getSeconds() % 60,
			    tiempo);		
		
		System.out.println(duracion.toSeconds());  //devuelve el numero total de segundos que ha transcurrido entre las dos horas

	}

}
