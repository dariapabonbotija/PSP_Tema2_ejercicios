package es.studium.ejemplos;


public class Ejemplo1 extends Thread{ // CONVIERTE LA CLASE EN UN HILO
	
	public Ejemplo1 (String nombre){
		super(nombre); // ASIGNA UN NOMBRE AL HILO
		
		// ESTE CONSTRUCTOR RECIBE UN STRING Y LO PASA AL CONSTRUCTOR DE LA CLASE PADRE (Thread)
	}
	
	public void run(){ //CÓDIGO QUE EJECUTA EL HILO (SIEMPRE TIENE QUE ESTAR)
		for (int i = 0; i < 10; i++){
			System.out.println(i + " " + getName());
		}
		
		System.out.println("Termina thread " + getName());
		
		// ESTE MÉTODO DEFINE LO QUE HARÁ EL HILO CUANDO SE EJECUTE.
		// ESTE MÉTODO NO SE EJECUTE DIRECTAMENTE; SE EJECUTA CUANDO LLAMAMOS A START() SOBRE EL HILO.
	}
	
	public static void main(String[] args){
		
		//SE CREAN LOS HILOS
		Ejemplo1 uno = new Ejemplo1("Pepe");
		Ejemplo1 dos = new Ejemplo1("Juan");
		
		// INICIA LA EJECUCIÓN QUE COINCIDE CON DEL HILO
		uno.start(); 
		dos.start();
		
		// DESPUÉS DE INICIAR AMBOS HILOS, EL HILO PRINCIPAL (main) IMPRIME:
		System.out.println("Termina el hilo principal (Thread main)");
	}
}

