package es.studium.ejercicios;

import java.util.Random;

public class Nombres implements Runnable{
	String nombre;

	// Constructor
	public Nombres(String n){
		this.nombre = n;
	}

	public void run(){
		for (int i = 0; i < 5; i++){
			System.out.println("Este es el Hilo: " + nombre);
			try{
				Thread.sleep(500);
			}
			catch (InterruptedException e){
				e.printStackTrace();
			}
		}
	}

	public static void main(String[] args){
		
		String[] planetas = {
				"Mercurio", "Venus", "Tierra", "Marte",
				"Júpiter", "Saturno", "Urano", "Neptuno", "Plutón"
		};

		Random random = new Random();

		// Crear 3 hilos con nombres de planetas aleatorios
		
		for (int i = 1; i <= 3; i++){
			String nombrePlaneta = planetas[random.nextInt(planetas.length)];
			Nombres nombres = new Nombres(nombrePlaneta);
			Thread hilo = new Thread(nombres);
			hilo.start();
		}
	}
}