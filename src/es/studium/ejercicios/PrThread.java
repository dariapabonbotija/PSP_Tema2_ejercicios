package es.studium.ejercicios;

public class PrThread extends Thread{
	
	public PrThread (String s) {
		super(s);
	}
	
	public void run() {
		
		boolean sigue = true;
		
		for(int i = 0; i <100 && sigue; i++) {
			
			try {
				System.out.println(getName()+ ": "+i);
				sleep(500);
				if(i==10) {
					interrupt();
				}
			}
			catch(InterruptedException e) {
				System.out.println(getName() + " interrumpido...");
				sigue = false;
			}
		}
	}

	public static void main(String[] args) {
		PrThread p = new PrThread("Hilo");
		p.start();

	}

}
