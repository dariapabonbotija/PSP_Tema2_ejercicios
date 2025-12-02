package es.studium.ejercicios;

public class Palabra implements Runnable {
	String palabra;
	Thread hilo;
	
	// 1. Constructor: Creamos el objeto Runnable y el objeto Thread que lo ejecutará.

	Palabra (String palabra){
		this.palabra = palabra;
		
		// Inicializamos el Thread aquí, ya que 'UsaPalabra' no lo puede hacer.
		// El nombre del hilo es opcional, pero ayuda a la depuración.
		hilo = new Thread(this, palabra);
	}
	
	// 2. Método start() simulado: Permite a UsaPalabra llamar a pal1.start()
	// pero en realidad ejecuta el start() del objeto Thread interno.
	public void start() {
		hilo.start();
	}
	
	// 3. Método join() simulado: Permite a UsaPalabra llamar a pal1.join()
	// y espera a que el objeto Thread interno termine.
	public void join() {
		try {
			hilo.join();
		} catch(InterruptedException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void run() {
		
		// La lógica de la tarea se mantiene en run()
		boolean palindromo = true;
		// El hilo ya está inicializado en el constructor, no hay que hacerlo aquí.
	
		int i = 0;
		int j = palabra.length() - 1;
		
		while(palindromo && i < j){
			
			if(palabra.charAt(i) == palabra.charAt(j)){
				++i;
				--j;
			}
			
			else{
				palindromo = false;
			}
		}
		
		if(palindromo)
			System.out.println("La palabra " + palabra + " sí es un palíndromo.");
		else
			System.out.println("La palabra " + palabra + " no es un palíndromo.");

	}

}
