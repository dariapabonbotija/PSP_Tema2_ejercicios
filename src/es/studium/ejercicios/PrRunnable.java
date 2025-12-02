package es.studium.ejercicios;

public class PrRunnable implements Runnable {
	
	String nombre;
	Thread hilo;
	
	/*
	 * Normalemnte en el constructor se usa el super en la clase madre para darle nombre
	 * pero aqui como no hereda de nadie, no hace falta el constructor. 
	 * Pero sí. si tu clase tiene una serie de atributos
	 */
	
	public PrRunnable(String nombre) {
		this.nombre = nombre;
		hilo = new Thread(this, nombre); //Asociamos el Runnable al Thread
	}

	@Override
	public void run() {
		boolean sigue = true;
		
		/*
		 * Muestra el número de interación
		 * Cuando llega a i == 10 se interrumpe a sí mismo
		 */
		
		for(int i = 0; i <100 && sigue; i++) {
			try {
				
				//Obtenemos el nombre del hilo actual
				System.out.println(Thread.currentThread().getName() + ": "+i);
				
				Thread.sleep(500);
				
				if(i==10) {
					hilo.interrupt(); //Interrumpimos este mismo hilo
				}
			} catch (InterruptedException e) {
				System.out.println(Thread.currentThread().getName()+" interrumpido...");
				sigue= false;
			}
		}
		
	}
	
	public static void main (String[] args) {
		PrRunnable p = new PrRunnable("Hilo");
		p.hilo.start();
	}
	

}
