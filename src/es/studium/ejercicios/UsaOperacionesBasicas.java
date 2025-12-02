package es.studium.ejercicios;

public class UsaOperacionesBasicas {

	public static void main (String[] args) throws InterruptedException{

		OperacionesBasicas hilo1 = new OperacionesBasicas("Uno", 0, 8);

		OperacionesBasicas hilo2 = new OperacionesBasicas("Dos", 3, 6);

		OperacionesBasicas hilo3 = new OperacionesBasicas("Tres", 82, 17);


		// A continuación lanzamos los hilos

		hilo1.start();

		hilo2.start();

		hilo3.start();

		// Esperamos a que terminen los hilos


		hilo1.join();

		hilo2.join();

		hilo3.join();


		System.out.println("Hilos terminados.");


	}

}