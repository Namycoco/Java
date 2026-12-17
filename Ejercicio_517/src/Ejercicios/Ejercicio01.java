
/*
 * Objetivo: Lanzamiento de dados, tres jugadores lanzarán dados de seis caras
 * que contendrán del 1 al 6, necesitamos tres dados, se lanzarán y la cifra
 * obtenida se irá sumando y se acumulará la cifra, después se mostrará.
 * Autor: Noemi
 * Fecha: 14/12/2026
 */

package Ejercicios;

import libtarea3.Dado;

public class Ejercicio01 {



	public static void main(String[] args) {

		// 1- Crear un número máximo aleatorio elegido entre el 30 y el 60.

		int numeroMaximo = (int) ((Math.random() * 30) + 30);

		// 2- Crear los tres jugadores cada uno con un dado de 6 caras.

		Dado dado1, dado2, dado3;

			dado1 = new Dado();
	
			dado2 = new Dado();

			dado3 = new Dado();


		// 3- Lanzamiento de dados y suma de las puntuaciones obtenidas al lanzar hasta el número máximo
		// 3-1 Lanzar cada uno de los dados y 5-2 Todos los lanzamientos de los tres dados
		
		byte ultimoLanzJ1, ultimoLanzJ2, ultimoLanzJ3;
		int lanzActual=1;
		
		System.out.println("\t \t JUGADOR 1 \t JUGADOR 2 \t JUGADOR 3");
		System.out.println("__________________________________________________________");
		
		do {

			ultimoLanzJ1 = dado1.lanzar();
			ultimoLanzJ2 = dado2.lanzar();
			ultimoLanzJ3 = dado3.lanzar();
			
			System.out.printf("Lanzamiento %d \t\t %d \t\t %d \t\t %d%n", lanzActual, ultimoLanzJ1, ultimoLanzJ2, ultimoLanzJ3);
			lanzActual++;

			
		// 3-2 Acumular las puntuaciones de todos los dados en todos los lanzamientos controlando que no supere el máximo
			
		} while (dado1.getSumaPuntuacionHistorica() + dado2.getSumaPuntuacionHistorica() + dado3.getSumaPuntuacionHistorica()  < numeroMaximo);

		
		

		

		// 4- Comprobar dado ganador y 5-4 dado ganador y puntos obtenidos en el último lanzamiento
		
		byte puntuacionGanadora = (byte) Mayor.mayor(ultimoLanzJ1, ultimoLanzJ2, ultimoLanzJ3);

		// Comprobamos qué jugador ha obtenido esa puntuación.

		if (ultimoLanzJ1 == puntuacionGanadora) {

		    System.out.printf("%nGana el jugador 1! sacando un %d%n%n", puntuacionGanadora);

		} else if (ultimoLanzJ2 == puntuacionGanadora) {

		    System.out.printf("%nGana el jugador 2! sacando un %d%n%n", puntuacionGanadora);

		} else {

		    System.out.printf("%nGana el jugador 3! sacando un %d%n%n", puntuacionGanadora);

		}
		
		
		// 5- Mostrar todos los resultados
		// 5-1 Numero máximo de puntos
		
		System.out.printf("El número máximo de puntos era: %d%n%n", numeroMaximo);
		
		// 5-3 Suma de las puntuaciones de todos los lanzamientos realizados
		
		System.out.printf("La suma de todos los lanzamientos es : %d%n%n", (dado1.getSumaPuntuacionHistorica() + dado2.getSumaPuntuacionHistorica() + dado3.getSumaPuntuacionHistorica()));
	
		// 5-5 Numero de veces que ha salido en todo el juego la puntuacion obtenida por el dado ganador
		
		try {
		
		System.out.printf("El valor ganador (%d) ha salido un total de %d veces%n%n", puntuacionGanadora, Dado.getNumeroVecesCaraGlobal(puntuacionGanadora));
		
		}catch(IllegalArgumentException ex1) {
			System.out.println("Error: " + ex1.getMessage()); 
		}
		
		// 5-6 Numero total de lanzamientos
		
		System.out.printf("Entre todos se han lanzado los dados un total de %d veces%n%n", Dado.getNumeroLanzamientosGlobal());
		
		// 5-7 Puntos de todos los lanzamientos del dado ganado, en cadena de texto
		
		int mayor = Mayor.mayor(ultimoLanzJ1, ultimoLanzJ2, ultimoLanzJ3);
	
		if (ultimoLanzJ1 == mayor) {
		    System.out.printf("Serie del Jugador 1: %s%n%n", dado1.getSerieHistoricaLanzamientos());
		} else if (ultimoLanzJ2 == mayor) {
		    System.out.printf("Serie del Jugador 2: %s%n%n", dado2.getSerieHistoricaLanzamientos());
		} else {
		    System.out.printf("Serie del Jugador 3: %s%n%n", dado3.getSerieHistoricaLanzamientos());
		}
	}

}

