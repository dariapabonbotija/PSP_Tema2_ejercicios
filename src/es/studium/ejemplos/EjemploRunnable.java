package es.studium.ejemplos;

public class EjemploRunnable implements Runnable{
	

	public void run(){
		
		for (int i = 0; i < 10; i++){
			System.out.println(i + " " + Thread.currentThread().getName());
		}
		System.out.println("Termina thread " + Thread.currentThread().getName());
	}
	
	public static void main(String[] args){
		
		// CREAMOS DOS OBJETOS DE LA CLASE THREADEJEMPLORUNNABLE
		
		EjemploRunnable objRunnable1 = new EjemploRunnable();
		EjemploRunnable objRunnable2 = new EjemploRunnable();
		
		// CREAMOS DOS HILOS
		// Y LE PASAMOS POR PARÁMETROS LOS OBJETOS DE LA CLASE EJEMPLORUNNABLE
		
		Thread primerHilo = new Thread (objRunnable1);
		primerHilo.setName("Pepe");
		Thread segundoHilo = new Thread (objRunnable2);
		segundoHilo.setName("Juan");
		
		// HEMOS CREADO DOS HILOS PRIMERO Y SEGUNDO, PERO NO SE HAN EJECUTADO
		// PARA PODERLO EJECUTAR SE DEBE LLAMAR AL MÉTODO START()
		
		primerHilo.start();
		segundoHilo.start();
		
		System.out.println("Termina el hilo principal (Thread main)");
	}
}
