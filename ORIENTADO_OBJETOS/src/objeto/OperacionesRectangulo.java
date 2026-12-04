package objeto;

import java.awt.Point;
import java.awt.Rectangle;

public class OperacionesRectangulo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Declaramos la clase Rectangle
		Rectangle rectangulo1;
		
		
		//Isntaciamos y le asignamos un constructor sin parámetros:
		rectangulo1 = new Rectangle();
		
		System.out.println(rectangulo1.toString());  //ToString convierte los datos en una cadena de caracteres, toString es un método de objeto porque se lo aplicamos a un objeto.
		
		//usamos el constructor point
		Point punto1;
		
		punto1 = new Point(5,3);
		
		Rectangle rectangulo2 = new Rectangle(punto1);
		System.out.println(rectangulo2.toString());
		
		//Usamos el metodo setSize para cambiar base y altura setSize(int width, int height
		rectangulo1.setSize(7, 3);
		System.out.println(rectangulo1.toString());
		
		//Manipulamos punteros:
		
		Rectangle r1 = rectangulo1;  //ahora puedo acceder a rectangulo1 también desde r1
		
		r1.setSize(5, 8);
		System.out.println(rectangulo1.toString());
		
	
		r1 = rectangulo2;
		r1.setSize(4, 1);
		System.out.println(rectangulo1.toString());
		System.out.println(rectangulo2.toString());
		
		
		
		/*
		 * Objetivo:un metodo calcula el area del rectangulo : base*altura
				un metodo calcula el perimetro = 2*base + 2*altura
				le paso como parametro un rectangulo y me va a devolver decimal
		 */
		
		
		//llamamos al método
		
		double area = area(rectangulo1);
		System.out.println("El área de "+ rectangulo1 +  " es "+area);
		
		double perimetro = perimetro(rectangulo2);
		System.out.println("El perimetro de "+rectangulo2+" es "+perimetro);
		
		//llamar al booleano
		
		Rectangle r5 = new Rectangle();
		r5.setSize(2, 2);
		
		Rectangle r2 = new Rectangle();
		r2.setSize(2, 2);
		
		boolean r6 = r5.equals(r2);
		
		System.out.println(r6);
		
	
		
	}
	//Devuelve el area del rectangulo
	public static double area (Rectangle r) {
		double base = r.getWidth();
		double altura = r.getHeight();
		return base*altura;
		
		}
	//Devuelve el perimetro del rectangulo
	public static double perimetro (Rectangle r) {
		double base = r.getWidth();
		double altura = r.getHeight();
		return 2*base + 2*altura;
		
	}


	

}
