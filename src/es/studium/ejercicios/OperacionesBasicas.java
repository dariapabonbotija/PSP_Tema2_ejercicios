package es.studium.ejercicios;

public class OperacionesBasicas extends Thread {

	int x, y;
	
	//CONSTRUCTOR CON NOMBRE DEL HILO
	OperacionesBasicas(String nombre, int num1, int num2){

		super(nombre); //NOMBRE DEL HILO
		x = num1;
		y = num2;

	}

	public void run(){

		System.out.println(x + " + " + y + " = " + (x + y) + " de hilo "+ getName());

		System.out.println(x + " - " + y + " = " + (x - y) + " de hilo "+ getName());

		System.out.println(x + " * " + y + " = " + (x * y) + " de hilo "+ getName());

		System.out.println(x + " / " + y + " = " + ((float)x /(float) y) + " de hilo "+ getName());

	}


}
