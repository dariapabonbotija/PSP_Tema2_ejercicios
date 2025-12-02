package es.studium.ejercicios;

public class HiloSimple2 implements Runnable{
	String nombre;
	// Constructor
	public HiloSimple2(String n){
		
		this.nombre = n;
	}
	
	// Método run
	public void run(){
		for (int i = 0; i < 10; i++){
			System.out.println("Este es el Hilo: " + nombre); // No existe el método getName()

		}
	}

	// Método main
	public static void main(String[] args){
		
		HiloSimple2 h = new HiloSimple2("Hilo de Prueba");
		
		Thread miHilo = new Thread(h);
		miHilo.start();
	}
}
