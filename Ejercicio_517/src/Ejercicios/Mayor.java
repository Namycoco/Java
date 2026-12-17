package Ejercicios;

public class Mayor {

    // Calcula el mayor de tres números
	public static int mayor(int num1, int num2, int num3) {
	    int mayor = num1;

	    if (num2 > mayor) {
	        mayor = num2;
	    }

	    if (num3 > mayor) {
	        mayor = num3;
	    }

	    return mayor;
	}
}