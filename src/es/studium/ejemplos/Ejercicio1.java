package es.studium.ejemplos;

public class Ejercicio1 extends Thread{

	String nombre;

	//CONSTRUCTOR
	public Ejercicio1(String nombreHilo) {
		nombre = nombreHilo;
	}
	
	//MÉTODO RUN
	public void run(){

		for(int i = 0; i < 10; i++){

			System.out.println(i+" "+nombre);
		}
		System.out.println("Termina thread "+nombre);
	}
	
	//MÉTODO MAIN

	public static void main(String[] args) {

		Ejercicio1 e1 = new Ejercicio1("Hilo de Prueba");
		e1.start();
	}

}
