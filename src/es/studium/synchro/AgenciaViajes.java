package es.studium.synchro;

public class AgenciaViajes implements Runnable {

	private AsientosAvion aa = new AsientosAvion();

	// CAMBIO 1: SE HA AÑADIDO 'IMPLEMENTS RUNNABLE' A LA DECLARACIÓN DE LA CLASE
	public void run() {
		gestionaAsientosAvion(3);
		if (aa.getAsientosLibres() <= 0) {
			System.out.println("No hay asientos libres");
		}
	}

	// CAMBIO 2: SE HA INCORPORADO LA PALABRA RESERVADA 'SYNCHRONIZED' PARA CONTROLAR EL ACCESO DE HILOS
	// CAMBIO 3: SE HA CORREGIDO EL ERROR DE SINTAXIS 'VOID SYNCHRONIZED VOID' POR 'PUBLIC SYNCHRONIZED VOID'
	public synchronized void gestionaAsientosAvion(int numAsientosReserva) {

		// CAMBIO 4: SE HA AÑADIDO UN MENSAJE PARA INDICAR QUE EL HILO TIENE EL MONITOR (LLAVE DEL CANDADO)
		System.out.println(Thread.currentThread().getName() + " tiene la llave del candado");

		// COMPROBAMOS SI HAY ASIENTOS SUFICIENTES
		if (aa.getAsientosLibres() >= numAsientosReserva) {
			System.out.println(Thread.currentThread().getName() + " hará una reserva de " + numAsientosReserva + " plazas");

			try {
				// DORMIMOS EL HILO DURANTE UN SEGUNDO SIMULANDO TIEMPO REAL
				Thread.sleep(1000);
			} catch (InterruptedException ex) {
				ex.printStackTrace();
			}

			// HACEMOS LA RESERVA DE LOS ASIENTOS
			aa.reservaAsientos(numAsientosReserva);
			System.out.println(Thread.currentThread().getName() + " Reserva realizada con éxito. Las plazas libres ahora son " + aa.getAsientosLibres());
		} else {
			// CAMBIO 5: SE HA AMPLIADO LA INFORMACIÓN EN EL BLOQUE ELSE PARA INDICAR QUE NO HAY PLAZAS SUFICIENTES
			System.out.println(Thread.currentThread().getName() + " hará una reserva de " + numAsientosReserva + " plazas");
			System.out.println("No hay plazas suficientes para " + Thread.currentThread().getName() + ". Las plazas libres son " + aa.getAsientosLibres());

			try {
				Thread.sleep(1000);
			} catch (InterruptedException ex) {
				ex.printStackTrace();
			}
		}

		// CAMBIO 6: SE HA AÑADIDO UN MENSAJE FINAL PARA INDICAR QUE EL HILO LIBERA EL MONITOR (DEJA LA LLAVE)
		System.out.println(Thread.currentThread().getName() + " deja la llave del candado");
	}
}
