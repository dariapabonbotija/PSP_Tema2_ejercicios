package es.studium.ejercicios;

import java.util.Random;

public class Nombres2 extends Thread {

	public Nombres2(String nombre) {
		super(nombre);
	}

	public void run() {
		for (int i = 0; i < 5; i++){
			System.out.println("Este es el Hilo " + getName());
		}
	}
	
	public static void main(String args[]) {
		String[] nombres = {
				"Mercurio", "Venus", "Tierra", "Marte",
				"Júpiter", "Saturno", "Urano", "Neptuno", "Plutón"};
		
		Random aleatorio = new Random();
		
		for(int i = 0; i<3; i++) {
			new Nombres2(nombres[aleatorio.nextInt(9)]).start();
		}
	}
}
