package es.studium.synchro;

public class Monitor {

	// CAMBIO 1: SE SUSTITUYE EL ATRIBUTO ÚNICO 'NUMERO' POR UN ARRAY 'PILANUMEROS' DE 6 POSICIONES (BUFFER)
	private int pilaNumeros[] = new int[6];

	// CAMBIO 2: SE AÑADEN VARIABLES DE CONTROL: UN ÍNDICE (SEGNUM) Y ESTADOS BOOLEANOS (LLENA/VACÍA)
	private int segNum = 0;
	private boolean pilaLlena = false;
	private boolean pilaVacia = true;

	// CAMBIO 3: EN 'COGER', SE IMPLEMENTA UN BUCLE 'WHILE' CON 'WAIT()' PARA GESTIONAR LA ESPA SI LA PILA ESTÁ VACÍA
	public synchronized int coger() {
		// SI LA PILA SE ENCUENTRA VACÍA ENVÍA EL HILO A LA PILA DE ESPERA
		while (pilaVacia) {
			try {
				wait();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}

		// CAMBIO 4: SE ACTUALIZA EL ÍNDICE Y LOS ESTADOS DE LA PILA TRAS CONSUMIR EL DATO
		segNum--;
		if (segNum == 0) {
			pilaVacia = true;
		}

		pilaLlena = false;

		// CAMBIO 5: SE AÑADE 'NOTIFY()' PARA DESPERTAR A OTROS HILOS (PRODUCTORES) QUE ESTÉN ESPERANDO
		notify();

		return (pilaNumeros[segNum]);
	}

	// CAMBIO 6: EN 'DEJAR', SE IMPLEMENTA 'WAIT()' PARA QUE EL PRODUCTOR ESPERE SI LA PILA ESTÁ LLENA
	public synchronized void dejar(int num) {
		while (pilaLlena) {
			try {
				wait();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}

		// CAMBIO 7: EL NÚMERO SE ALMACENA EN LA POSICIÓN DEL ÍNDICE ACTUAL Y SE INCREMENTA ESTE
		pilaNumeros[segNum] = num;
		segNum++;

		// CAMBIO 8: SE EVALÚA SI SE HA ALCANZADO EL LÍMITE (6) PARA MARCAR LA PILA COMO LLENA
		if (segNum == 6) {
			pilaLlena = true;
		}

		pilaVacia = false;

		// CAMBIO 9: SE USA 'NOTIFY()' PARA AVISAR A LOS CONSUMIDORES QUE YA HAY DATOS DISPONIBLES
		notify();
	}
}
