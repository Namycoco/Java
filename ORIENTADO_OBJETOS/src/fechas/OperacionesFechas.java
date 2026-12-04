package fechas;

import java.time.LocalDate;
import java.util.Scanner;

public class OperacionesFechas {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);
		
		//declarar objeto de tipo LocalDate
		
		LocalDate fecha1;

		//Pedir al usuario los datos: año, mes, día
		
		System.out.println("Dame un año: ");
		int anyo = teclado.nextInt();
		
		System.out.println("Dame un mes: ");
		int mes = teclado.nextInt();
		
		System.out.println("Dame un día: ");
		int dia = teclado.nextInt();
		
		//al ser un método estático hay que anteponer el nombre de la clase:
		
		fecha1 = LocalDate.of(anyo, mes, dia);  //Con el metodo of, somos capaces de generar un objeto de tipo fecha
		
		//Mostrar:
		
		System.out.println(fecha1.toString()); //es lo mismo que esto: System.out.println(fecha1);
	}

}
