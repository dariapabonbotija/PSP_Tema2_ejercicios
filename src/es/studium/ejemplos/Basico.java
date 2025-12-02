package es.studium.ejemplos;

public class Basico{
	
	public static void main(String[] args){
		
		//CREAR
		
		HiloBasico h1 = new HiloBasico("Uno");
		HiloBasico h2 = new HiloBasico("Dos");
		HiloBasico h3 = new HiloBasico("Tres");
		
		//LANZAR
		
		h1.start();
		h2.start();
		h3.start();
		
		//ACABAR
		
		System.out.println("Programa Principal Finalizado...");
	}
}
